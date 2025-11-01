package com.facebook.messaging.photos.editing;

import android.net.Uri;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.google.common.base.Preconditions;
import p000X.C0C4;
import p000X.C40823JTz;

/* loaded from: classes8.dex */
public final class ImageLayer extends Layer {
    public final Uri A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;

    public ImageLayer(ArtItem artItem, C40823JTz c40823JTz, C40823JTz c40823JTz2, String str, String str2, float f, float f2, boolean z, boolean z2, boolean z3) {
        super(artItem, c40823JTz, c40823JTz2, str2, f, f2);
        Preconditions.checkNotNull(str);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        Preconditions.checkNotNull(uriA04);
        this.A00 = uriA04;
        this.A02 = z;
        this.A01 = z2;
        this.A03 = z3;
    }

    @Override // com.facebook.messaging.photos.editing.layer.Layer
    public boolean A05() {
        return false;
    }
}
