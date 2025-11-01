package p000X;

import android.text.style.ClickableSpan;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8px, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186418px extends C0JW {

    /* renamed from: $t */
    public final int f421$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C186418px(AbstractC38141kx abstractC38141kx) {
        this(abstractC38141kx, (String) null, (byte[]) null);
        this.f421$t = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        C186418px c186418px;
        Object obj4;
        Object obj5;
        switch (this.f421$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C186418px)) {
                    return false;
                }
                C186418px c186418px2 = (C186418px) obj;
                if (c186418px2.f421$t != 0 || !C24750yX.areEqual(this.A01, c186418px2.A01) || !C24750yX.areEqual(this.A02, c186418px2.A02)) {
                    return false;
                }
                obj2 = this.A00;
                obj3 = c186418px2.A00;
                return obj2 != obj3;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C186418px)) {
                    return false;
                }
                c186418px = (C186418px) obj;
                if (c186418px.f421$t != 1 || !C24750yX.areEqual(this.A01, c186418px.A01)) {
                    return false;
                }
                obj4 = this.A00;
                obj5 = c186418px.A00;
                return C24750yX.areEqual(obj4, obj5) && C24750yX.areEqual(this.A02, c186418px.A02);
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C186418px)) {
                    return false;
                }
                c186418px = (C186418px) obj;
                if (c186418px.f421$t != 2 || !C24750yX.areEqual(this.A00, c186418px.A00)) {
                    return false;
                }
                obj4 = this.A01;
                obj5 = c186418px.A01;
                if (C24750yX.areEqual(obj4, obj5)) {
                    return false;
                }
            case 3:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C186418px)) {
                    return false;
                }
                C186418px c186418px3 = (C186418px) obj;
                if (c186418px3.f421$t != 3 || !C24750yX.areEqual(this.A02, c186418px3.A02) || !C24750yX.areEqual(this.A00, c186418px3.A00)) {
                    return false;
                }
                obj2 = this.A01;
                obj3 = c186418px3.A01;
                if (obj2 != obj3) {
                }
                break;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        switch (this.f421$t) {
            case 0:
                iHashCode = 0;
                iHashCode2 = ((AnonymousClass001.A00(this.A01) * 31) + C18P.A05(this.A02)) * 31;
                Integer num = (Integer) this.A00;
                if (num != null) {
                    iHashCode = AbstractC44872L9l.A00(num);
                    break;
                }
                break;
            case 1:
                int iA06 = C18N.A06(this.A01);
                byte[] bArr = (byte[]) this.A00;
                iHashCode2 = (iA06 + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
                iHashCode = AbstractC93734aB.A04(this.A02);
                break;
            case 2:
                iHashCode2 = ((this.A00.hashCode() * 31) + this.A01.hashCode()) * 31;
                iHashCode = this.A02.hashCode();
                break;
            case 3:
                iHashCode = ((this.A02.hashCode() * 31) + this.A00.hashCode()) * 31;
                Object obj = this.A01;
                if (obj != null) {
                    iHashCode2 = obj.hashCode();
                    break;
                } else {
                    iHashCode2 = 0;
                    break;
                }
            default:
                return super.hashCode();
        }
        return iHashCode2 + iHashCode;
    }

    public String toString() {
        if (3 - this.f421$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("XmaCta(title=");
        sbA0k.append(this.A02);
        sbA0k.append(", callToAction=");
        sbA0k.append(this.A00);
        sbA0k.append(", icon=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    @NeverInline
    public C186418px(EnumC78663l7 enumC78663l7, InterfaceC1519178w interfaceC1519178w, String str) {
        this.f421$t = 3;
        C24750yX.A0G(str, 1);
        this.A02 = str;
        this.A00 = interfaceC1519178w;
        this.A01 = enumC78663l7;
    }

    @NeverInline
    public C186418px(List list, Function1 function1) {
        this.f421$t = 2;
        String string = AbstractC066106z.A00().toString();
        this.f421$t = 2;
        C24750yX.A0G(string, 3);
        this.A00 = list;
        this.A01 = function1;
        this.A02 = string;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C186418px(String str, CharSequence charSequence) {
        this(charSequence, (Integer) null, str);
        this.f421$t = 0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C186418px(InterfaceC1519178w interfaceC1519178w, String str) {
        this((EnumC78663l7) null, interfaceC1519178w, str);
        this.f421$t = 3;
    }

    public C186418px(AbstractC38141kx abstractC38141kx, String str, byte[] bArr) {
        this.f421$t = 1;
        this.A01 = abstractC38141kx;
        this.A00 = bArr;
        this.A02 = str;
    }

    public C186418px(ClickableSpan clickableSpan, C206669r6 c206669r6, String str) {
        this.f421$t = 4;
        this.A02 = str;
        this.A00 = clickableSpan;
        this.A01 = c206669r6;
    }

    @NeverInline
    public C186418px(CharSequence charSequence, Integer num, String str) {
        this.f421$t = 0;
        this.A01 = charSequence;
        this.A02 = str;
        this.A00 = num;
    }
}
