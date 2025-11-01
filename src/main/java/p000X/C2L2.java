package p000X;

import android.net.Uri;
import com.facebook.common.time.RealtimeSinceBootClock;

/* renamed from: X.2L2, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2L2 implements InterfaceC90034Hy {
    public final String A00;
    public final int A01;
    public final InterfaceC90034Hy A02;
    public final C2C8 A03;
    public final C78303kQ A04;
    public final C49272Fd A05;
    public final String A06;

    public C2L2(InterfaceC90034Hy interfaceC90034Hy, C2C8 c2c8, C78303kQ c78303kQ, C49272Fd c49272Fd, String str, String str2) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(c49272Fd, 3);
        C24750yX.A0G(c2c8, 4);
        this.A00 = str;
        this.A04 = c78303kQ;
        this.A05 = c49272Fd;
        this.A03 = c2c8;
        this.A02 = interfaceC90034Hy;
        this.A06 = str2;
        int iHashCode = ((((((str.hashCode() * 31) + (c78303kQ != null ? c78303kQ.hashCode() : 0)) * 31) + c49272Fd.hashCode()) * 31) + this.A03.hashCode()) * 31;
        InterfaceC90034Hy interfaceC90034Hy2 = this.A02;
        int iHashCode2 = (iHashCode + (interfaceC90034Hy2 != null ? interfaceC90034Hy2.hashCode() : 0)) * 31;
        String str3 = this.A06;
        this.A01 = iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        RealtimeSinceBootClock.A00.now();
    }

    @Override // p000X.InterfaceC90034Hy
    public boolean AI6(Uri uri) {
        return AbstractC18130li.A0V(this.A00, C24750yX.A03(uri), false);
    }

    @Override // p000X.InterfaceC90034Hy
    public String BMF() {
        return this.A00;
    }

    @Override // p000X.InterfaceC90034Hy
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (C24750yX.areEqual(getClass(), obj != null ? obj.getClass() : null)) {
            if (obj == null) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.imagepipeline.cache.BitmapMemoryCacheKey");
                throw C0RU.createAndThrow();
            }
            C2L2 c2l2 = (C2L2) obj;
            if (C24750yX.areEqual(this.A00, c2l2.A00) && C24750yX.areEqual(this.A04, c2l2.A04) && C24750yX.areEqual(this.A05, c2l2.A05) && C24750yX.areEqual(this.A03, c2l2.A03) && C24750yX.areEqual(this.A02, c2l2.A02) && C24750yX.areEqual(this.A06, c2l2.A06)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC90034Hy
    public int hashCode() {
        return this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BitmapMemoryCacheKey(sourceString=");
        sbA0k.append(this.A00);
        sbA0k.append(", resizeOptions=");
        sbA0k.append(this.A04);
        sbA0k.append(", rotationOptions=");
        sbA0k.append(this.A05);
        sbA0k.append(", imageDecodeOptions=");
        sbA0k.append(this.A03);
        sbA0k.append(", postprocessorCacheKey=");
        sbA0k.append(this.A02);
        sbA0k.append(", postprocessorName=");
        sbA0k.append(this.A06);
        return C18P.A0o(sbA0k);
    }
}
