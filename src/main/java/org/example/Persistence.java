package org.example;

public abstract class Persistence
{
    abstract void save();
}
class SaveToFile extends Persistence
{
    @Override
    void save()
    {
    //Business Logic
    }
}

class SaveToDB extends Persistence
{
    @Override
    void save()
    {
     //Business Logic
    }
}
