package p000X;

import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.3yx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C85713yx {
    public final int A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final Rect[] A04;
    public final String[] A05;
    public final C53550QNp[][] A06;

    public C85713yx(String str, String str2, Rect[] rectArr, String[] strArr, C53550QNp[][] c53550QNpArr, int i) {
        this.A01 = str;
        String queryParameter = Uri.parse(str).getQueryParameter("v");
        this.A02 = TextUtils.isEmpty(queryParameter) ? XplatRemoteAsset.UNKNOWN : queryParameter;
        this.A03 = str2;
        this.A04 = rectArr;
        this.A00 = i;
        this.A05 = strArr;
        this.A06 = c53550QNpArr;
    }
}
