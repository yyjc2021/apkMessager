package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.2Ix */
/* loaded from: classes2.dex */
public final class C50192Ix implements InterfaceC75743dY {
    public final Integer A00;
    public final Object A01;

    public C50192Ix(Integer num, Object obj) {
        C24750yX.A0G(num, 1);
        this.A00 = num;
        this.A01 = obj;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "ON_VISIBLE";
            case 1:
                return "ON_INVISIBLE";
            case 2:
                return "ON_FOCUSED";
            case 3:
                return "ON_UNFOCUSED";
            case 4:
                return "ON_FULL_IMPRESSION";
            case 5:
                return "ON_VISIBILITY_CHANGED";
            default:
                return "VISIBILITY";
        }
    }

    @Override // p000X.InterfaceC75743dY
    public void A92(AnonymousClass205 anonymousClass205, C41681s6 c41681s6) {
        String str;
        C24750yX.A0G(anonymousClass205, 1);
        int iIntValue = this.A00.intValue();
        Object obj = this.A01;
        switch (iIntValue) {
            case 0:
                str = "null cannot be cast to non-null type kotlin.Function1<com.facebook.litho.VisibleEvent, kotlin.Unit>";
                if (obj != null) {
                    C07260Aa.A04(obj, 1);
                    C49332Fj c49332Fj = new C49332Fj((Function1) obj);
                    C2G8 c2g8A01 = AnonymousClass205.A01(anonymousClass205);
                    c2g8A01.A04 |= 8;
                    c2g8A01.A0F = c49332Fj;
                    return;
                }
                break;
            case 1:
                str = "null cannot be cast to non-null type kotlin.Function1<com.facebook.litho.InvisibleEvent, kotlin.Unit>";
                if (obj != null) {
                    C07260Aa.A04(obj, 1);
                    C49332Fj c49332Fj2 = new C49332Fj((Function1) obj);
                    C2G8 c2g8A012 = AnonymousClass205.A01(anonymousClass205);
                    c2g8A012.A04 |= 64;
                    c2g8A012.A0C = c49332Fj2;
                    return;
                }
                break;
            case 2:
                str = "null cannot be cast to non-null type kotlin.Function1<com.facebook.litho.FocusedVisibleEvent, kotlin.Unit>";
                if (obj != null) {
                    C07260Aa.A04(obj, 1);
                    C49332Fj c49332Fj3 = new C49332Fj((Function1) obj);
                    C2G8 c2g8A013 = AnonymousClass205.A01(anonymousClass205);
                    c2g8A013.A04 |= 16;
                    c2g8A013.A0A = c49332Fj3;
                    return;
                }
                break;
            case 3:
                str = "null cannot be cast to non-null type kotlin.Function1<com.facebook.litho.UnfocusedVisibleEvent, kotlin.Unit>";
                if (obj != null) {
                    C07260Aa.A04(obj, 1);
                    C49332Fj c49332Fj4 = new C49332Fj((Function1) obj);
                    C2G8 c2g8A014 = AnonymousClass205.A01(anonymousClass205);
                    c2g8A014.A04 |= 128;
                    c2g8A014.A0D = c49332Fj4;
                    return;
                }
                break;
            case 4:
                str = "null cannot be cast to non-null type kotlin.Function1<com.facebook.litho.FullImpressionVisibleEvent, kotlin.Unit>";
                if (obj != null) {
                    C07260Aa.A04(obj, 1);
                    C49332Fj c49332Fj5 = new C49332Fj((Function1) obj);
                    C2G8 c2g8A015 = AnonymousClass205.A01(anonymousClass205);
                    c2g8A015.A04 |= 32;
                    c2g8A015.A0B = c49332Fj5;
                    return;
                }
                break;
            case 5:
                str = "null cannot be cast to non-null type kotlin.Function1<com.facebook.litho.VisibilityChangedEvent, kotlin.Unit>";
                if (obj != null) {
                    C07260Aa.A04(obj, 1);
                    C49332Fj c49332Fj6 = new C49332Fj((Function1) obj);
                    C2G8 c2g8A016 = AnonymousClass205.A01(anonymousClass205);
                    c2g8A016.A04 |= 65536;
                    c2g8A016.A0E = c49332Fj6;
                    return;
                }
                break;
            default:
                if (obj instanceof C70173Jq) {
                    int i = ((C70173Jq) obj).A00;
                    C42051so c42051soA02 = AnonymousClass205.A02(anonymousClass205);
                    C70173Jq c70173Jq = new C70173Jq(i);
                    c42051soA02.A0H |= 17179869184L;
                    c42051soA02.A0c = c70173Jq;
                    anonymousClass205.A0A = true;
                    return;
                }
                return;
        }
        C24750yX.A0K(obj, str);
        throw C0RU.createAndThrow();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C50192Ix) {
                C50192Ix c50192Ix = (C50192Ix) obj;
                if (this.A00 != c50192Ix.A00 || !C24750yX.areEqual(this.A01, c50192Ix.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A00;
        return ((C18Q.A03(num, A00(num)) * 31) + AnonymousClass001.A00(this.A01)) * 31;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VisibilityStyleItem(field=");
        sbA0k.append(A00(this.A00));
        sbA0k.append(", value=");
        sbA0k.append(this.A01);
        sbA0k.append(", tag=");
        sbA0k.append((String) null);
        return C18P.A0o(sbA0k);
    }
}
