package com.example.trippbuddyv10;

import android.net.Uri;
public class Memory {
    private Uri pictureUri;
    private Uri songUri;
    public Memory(Uri pictureUri, Uri songUri)
    {
        this.pictureUri = pictureUri;
        this.songUri = songUri;
    }
    public Uri getPictureUri()
    {
        return pictureUri;
    }
    public Uri getSongUri()
    {
        return songUri;
    }
}