package org.example.list;

import org.example.node.Node;

public class List<T>{

    private Node<T> node;

    public List(){}
    public List(T value){
        node=new Node<>();
        node.setValue(value);
    }

    public void addFirst(T value){
        if (node == null){
            node=new Node<>();
            node.setValue(value);
            return;
        }
        Node<T>current=node;
        node=new Node<>(value);
        node.setNext(current);
    }
    public void addLatest(T value){
        if (node==null){
            node=new Node<>();
            node.setValue(value);
            return;
        }
        Node<T>runner=this.node;
        while(runner.getNext()!=null){
            runner=runner.getNext();
        }
        runner.setNext(new Node<>(value));
    }
    public void removeFirst(){
        if (node==null)
            return;
        node=node.getNext();
    }
    public void removeLatest(){
        if (node==null)
            return;
        if (node.getNext()==null){
            node=null;
            return;
        }
        Node<T>runner=node;
        while (runner.getNext().getNext()!=null)
            runner=runner.getNext();
        runner.setNext(runner.getNext().getNext());
    }
    public int length(){
        if (node==null)
            return 0;
        if (node.getNext()==null)
            return 1;
        Node<T>runner=node;
        int len=0;
        while (runner!=null){
            runner=runner.getNext();
            len++;
        }
        return len;
    }
    public void addItem(T value){
        if (node==null){
            node=new Node<>();
            node.setValue(value);
            return;
        }
        Node<T>runner=this.node;
        while(runner.getNext()!=null){
            runner=runner.getNext();
        }
        runner.setNext(new Node<>(value));
    }
    public void addItem(int index,T value){
        if (index==0){
            addFirst(value);
        }
        else if (index==length()){
            addLatest(value);
        }
        else if(index>0&&index<length()){
            Node<T>runner=node;
            while (index>1){
                index--;
                runner=runner.getNext();
            }
            Node<T>add=new Node<>(value);
            add.setNext(runner.getNext());
            runner.setNext(add);
        }
    }
    public void addItem(T[]arr){
        if (node==null){
            if (arr==null)
                return;
            if (arr.length==1)
                node=new Node<>(arr[0]);
            else {
                node=new Node<>(arr[0]);
                Node<T>runner=node;
                for (int i=1;i< arr.length;i++){
                    runner.setNext(new Node<>(arr[i]));
                    runner=runner.getNext();
                }
            }
        }else {
            Node<T>runner=node;
            while (runner.getNext()!=null)
                runner=runner.getNext();
            for (T i:arr){
                runner.setNext(new Node<>(i));
                runner=runner.getNext();
            }
        }
    }
    public void removeItem(){
        if (node==null)
            return;
        if (node.getNext()==null){
            node=null;
            return;
        }
        Node<T>runner=node;
        while (runner.getNext().getNext()!=null)
            runner=runner.getNext();
        runner.setNext(runner.getNext().getNext());
    }
    public void removeItem(int index){
        if(index==0)
            removeFirst();
        else if (index==length()-1)
            removeLatest();
        else if (index>0&&index<length()){
            Node<T>runner=node;
            while (index>1){
                index--;
                runner=runner.getNext();
            }
            runner.setNext(runner.getNext().getNext());
        }
    }
    public T getItem(int index){
        if (index<0)
            return null;
        if (index>=length())
            return null;
        else if(index>=0&&index<length()){
            Node<T>runner=node;
            while (index>0){
                index--;
                runner=runner.getNext();
            }
            return runner.getValue();
        }
        return null;
    }
    public void setItem(int index,T value){
        if(index>-1&&index<length()){
            Node<T>runner=node;
            while (index>0){
                index--;
                runner=runner.getNext();
            }
            runner.setValue(value);
        }
    }

    @Override
    public String toString() {
        if (node==null)
            return "[]";
        Node<T>runner=node;
        String str="[";
        while (runner.getNext()!=null){
            str+=runner.getValue()+",";
            runner=runner.getNext();
        }
        str+=runner.getValue()+"]";
        return str;
    }
}
