package p000X;

import android.graphics.Rect;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.JWy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40895JWy {
    public float A00;
    public Rect A01;
    public boolean A04;
    public boolean A05;
    public Set A03 = AnonymousClass001.A0x();
    public ImmutableList A02 = ImmutableList.m410of();

    public void A00(Rect rect) {
        this.A01 = rect;
        C2N6.A07(rect, "windowInsetsPadding");
        if (this.A03.contains("windowInsetsPadding")) {
            return;
        }
        HashSet hashSet = new HashSet(this.A03);
        this.A03 = hashSet;
        hashSet.add("windowInsetsPadding");
    }
}
