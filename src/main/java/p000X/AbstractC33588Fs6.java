package p000X;

import android.net.Uri;
import android.provider.MediaStore;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.Fs6, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33588Fs6 {
    public static final Uri A00 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
    public static final String[] A01;

    static {
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object[]) new String[]{"_id", "_data", "_display_name", "mime_type", "date_modified", "datetaken", "orientation", Property.ICON_TEXT_FIT_WIDTH, Property.ICON_TEXT_FIT_HEIGHT, "_size"});
        A01 = AnonymousClass001.A1b(builder.build());
    }
}
