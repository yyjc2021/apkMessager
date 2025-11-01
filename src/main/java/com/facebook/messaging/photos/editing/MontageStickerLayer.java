package com.facebook.messaging.photos.editing;

import android.net.Uri;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.google.common.collect.ImmutableList;
import p000X.C18960nH;
import p000X.C40763JRi;
import p000X.FZN;

/* loaded from: classes8.dex */
public final class MontageStickerLayer extends Layer {
    public int A00;
    public C40763JRi A01;

    @Override // com.facebook.messaging.photos.editing.layer.Layer
    public boolean A06() {
        ImmutableList immutableList = this.A01.A01;
        return immutableList != null && immutableList.size() > 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Uri A0B() {
        C40763JRi c40763JRi = this.A01;
        ImmutableList immutableList = c40763JRi.A01;
        if (immutableList != null && immutableList.size() != 0) {
            return ((FZN) immutableList.get(this.A00)).A02;
        }
        Uri uri = c40763JRi.A00;
        if (uri != null) {
            return uri;
        }
        C18960nH.A0E("MontageStickerLayer", "getMontageStickerUri: thumbnailUri is null");
        return null;
    }
}
