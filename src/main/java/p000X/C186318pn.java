package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8pn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186318pn extends C0JW {

    /* renamed from: $t */
    public final int f411$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public static boolean A00(int i, Object obj) {
        return (obj instanceof C186318pn) && ((C186318pn) obj).f411$t == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        int i2;
        Object obj2;
        Object obj3;
        switch (this.f411$t) {
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                if (A00(i, obj)) {
                    return false;
                }
                C186318pn c186318pn = (C186318pn) obj;
                if (!C24750yX.areEqual(this.A00, c186318pn.A00)) {
                    return false;
                }
                obj2 = this.A01;
                obj3 = c186318pn.A01;
                return !C24750yX.areEqual(obj2, obj3);
            case 2:
                if (this == obj) {
                    return true;
                }
                i2 = 2;
                if (!A00(i2, obj)) {
                    return false;
                }
                C186318pn c186318pn2 = (C186318pn) obj;
                if (!C24750yX.areEqual(this.A01, c186318pn2.A01)) {
                    return false;
                }
                obj2 = this.A00;
                obj3 = c186318pn2.A00;
                if (!C24750yX.areEqual(obj2, obj3)) {
                }
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                i = 3;
                if (A00(i, obj)) {
                }
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                i = 4;
                if (A00(i, obj)) {
                }
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                i2 = 5;
                if (!A00(i2, obj)) {
                }
                break;
            case 6:
                if (this == obj) {
                    return true;
                }
                i = 6;
                if (A00(i, obj)) {
                }
                break;
            case 7:
                if (this == obj) {
                    return true;
                }
                i2 = 7;
                if (!A00(i2, obj)) {
                }
                break;
            default:
                return super.equals(obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0032 A[PHI: r0 r2
      0x0032: PHI (r0v12 java.lang.Object) = (r0v5 java.lang.Object), (r0v8 java.lang.Object), (r0v14 java.lang.Object) binds: [B:11:0x002a, B:9:0x0026, B:6:0x000a] A[DONT_GENERATE, DONT_INLINE]
      0x0032: PHI (r2v7 int) = (r2v1 int), (r2v3 int), (r2v8 int) binds: [B:11:0x002a, B:9:0x0026, B:6:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int hashCode() {
        int iA00;
        int iA02;
        Object obj;
        switch (this.f411$t) {
            case 1:
            case 6:
                iA02 = C18N.A06(this.A00);
                obj = this.A01;
                iA00 = obj != null ? 0 : obj.hashCode();
                return iA02 + iA00;
            case 2:
                iA00 = AnonymousClass001.A00(this.A01) * 31;
                iA02 = AbstractC93734aB.A02(this.A00);
                return iA02 + iA00;
            case 3:
            case 4:
                iA02 = C18N.A06(this.A00);
                obj = this.A01;
                return iA02 + iA00;
            case 5:
                iA02 = C18N.A06(this.A01);
                obj = this.A00;
                return iA02 + iA00;
            case 7:
                iA02 = this.A01.hashCode() * 31;
                obj = this.A00;
                if (obj != null) {
                }
                return iA02 + iA00;
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        if (5 - this.f411$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MentionsMatchResult(matchedParticipants=");
        sbA0k.append(this.A01);
        sbA0k.append(", matchedCommands=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @NeverInline
    public C186318pn(C5O9 c5o9, C112255Nq c112255Nq) {
        this.f411$t = 6;
        this.A00 = c112255Nq;
        this.A01 = c5o9;
    }

    @NeverInline
    public C186318pn(C130906Du c130906Du, InterfaceC21909AcT interfaceC21909AcT) {
        this.f411$t = 7;
        C24750yX.A0G(interfaceC21909AcT, 1);
        this.A01 = interfaceC21909AcT;
        this.A00 = c130906Du;
    }

    @NeverInline
    public C186318pn(InterfaceC140066gz interfaceC140066gz, Map map) {
        this.f411$t = 2;
        this.A01 = map;
        this.A00 = interfaceC140066gz;
    }

    @NeverInline
    public C186318pn(InterfaceC161547hI interfaceC161547hI, C112255Nq c112255Nq) {
        this.f411$t = 1;
        C24750yX.A0G(c112255Nq, 1);
        this.A00 = c112255Nq;
        this.A01 = interfaceC161547hI;
    }

    @NeverInline
    public C186318pn(C8H4 c8h4, Function1 function1) {
        this.f411$t = 4;
        C24750yX.A0G(function1, 2);
        this.A00 = c8h4;
        this.A01 = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C186318pn(InterfaceC21909AcT interfaceC21909AcT) {
        this((C130906Du) null, interfaceC21909AcT);
        this.f411$t = 7;
    }

    @NeverInline
    public C186318pn(InterstitialTrigger interstitialTrigger) {
        this.f411$t = 3;
        C08540Fu c08540FuA0E = C05A.A0E();
        this.f411$t = 3;
        C24750yX.A0G(c08540FuA0E, 2);
        this.A00 = interstitialTrigger;
        this.A01 = c08540FuA0E;
    }

    @NeverInline
    public C186318pn(ImmutableList immutableList, ImmutableList immutableList2) {
        this.f411$t = 5;
        C24750yX.A0G(immutableList, 1);
        this.A01 = immutableList;
        this.A00 = immutableList2;
    }

    public C186318pn(List list, List list2) {
        this.f411$t = 0;
        C24750yX.A0G(list2, 2);
        this.A01 = list;
        this.A00 = list2;
    }
}
