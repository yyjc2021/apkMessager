package p000X;

import android.net.Uri;
import android.provider.MediaStore;
import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.6ld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C142546ld implements EB8 {
    public static final C142546ld A00 = new C142546ld();
    public static final String[] A01 = {"_data", "date_modified", "date_added", "media_type", Property.ICON_TEXT_FIT_WIDTH, Property.ICON_TEXT_FIT_HEIGHT, "mime_type", "_size", TraceFieldType.Duration, "orientation"};

    @Override // p000X.EB8
    public String AcX() {
        return ECE.A00(26);
    }

    @Override // p000X.EB8
    public String AiU() {
        return "_data";
    }

    @Override // p000X.EB8
    public String Aii() {
        return "date_modified";
    }

    @Override // p000X.EB8
    public String Akj() {
        return TraceFieldType.Duration;
    }

    @Override // p000X.EB8
    public String Aol() {
        return "_size";
    }

    @Override // p000X.EB8
    public String ArO() {
        return Property.ICON_TEXT_FIT_HEIGHT;
    }

    @Override // p000X.EB8
    public String B0R() {
        return "mime_type";
    }

    @Override // p000X.EB8
    public String B3b() {
        return "orientation";
    }

    @Override // p000X.EB8
    public String[] B7t() {
        return A01;
    }

    @Override // p000X.EB8
    public Uri B8O() {
        Uri contentUri = MediaStore.Files.getContentUri("external");
        C24750yX.A0C(contentUri);
        return contentUri;
    }

    @Override // p000X.EB8
    public String BCs() {
        return "media_type=1 OR media_type=3";
    }

    @Override // p000X.EB8
    public String BEm() {
        return "date_added DESC, date_modified DESC, _data DESC";
    }

    @Override // p000X.EB8
    public String BOg() {
        return Property.ICON_TEXT_FIT_WIDTH;
    }
}
