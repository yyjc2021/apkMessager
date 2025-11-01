package p000X;

import com.facebook.messaging.inbox.jewel.data.JewelDataProvider;

/* renamed from: X.DQh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28209DQh implements InterfaceC36322HNx {
    public final /* synthetic */ CTN A00;
    public final /* synthetic */ C5qI A01;
    public final /* synthetic */ C27232Cr5 A02;

    public C28209DQh(CTN ctn, C5qI c5qI, C27232Cr5 c27232Cr5) {
        this.A00 = ctn;
        this.A01 = c5qI;
        this.A02 = c27232Cr5;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f4  */
    @Override // p000X.InterfaceC36322HNx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void CIh(InterfaceC36411HRl interfaceC36411HRl) {
        D5Q d5q;
        String str;
        Object value;
        C24750yX.A0G(interfaceC36411HRl, 0);
        CTN ctn = this.A00;
        int iAs9 = interfaceC36411HRl.As9();
        C5qI c5qI = this.A01;
        C27232Cr5 c27232Cr5 = this.A02;
        if (iAs9 != 8) {
            if (iAs9 == 74) {
                JewelDataProvider jewelDataProvider = c27232Cr5.A02.A05;
                if (jewelDataProvider != null) {
                    EnumC25962CLi enumC25962CLi = c27232Cr5.A01;
                    int i = c27232Cr5.A00;
                    EnumC122785qF enumC122785qF = c5qI.A07;
                    EnumC122785qF enumC122785qF2 = EnumC122785qF.A02;
                    AnonymousClass533 anonymousClass533A01 = JewelDataProvider.A01(jewelDataProvider);
                    Iterable iterableA07 = enumC122785qF == enumC122785qF2 ? C17700kr.A00 : C24750yX.A07(c5qI);
                    C0WC c0wc = anonymousClass533A01.A03;
                    do {
                        value = c0wc.getValue();
                    } while (!c0wc.AH4(value, AbstractC12100Xa.A0q((Iterable) value, AbstractC12100Xa.A0x(iterableA07))));
                    JewelDataProvider.A00(jewelDataProvider, enumC122785qF).BiI(jewelDataProvider.A08, jewelDataProvider.A09, c5qI);
                    Long lValueOf = Long.valueOf(jewelDataProvider.A07());
                    String str2 = c5qI.A0A;
                    String str3 = c5qI.A0B;
                    String str4 = c5qI.A04;
                    boolean z = !c5qI.A02();
                    String str5 = enumC25962CLi.logTag;
                    String strA00 = c5qI.A00();
                    Long lA0l = C18N.A0l(i);
                    if (AbstractC122415pY.A00 != null) {
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(AbstractC122415pY.A01), "messenger_jewel_notification_event");
                        if (c62112rgA0A.isSampled()) {
                            C122425pZ c122425pZ = new C122425pZ();
                            c122425pZ.A01(C2KN.A0F, "major_surface");
                            c122425pZ.A01(C2KO.A0a, "minor_surface");
                            C122435pa c122435paA0A = AbstractC22362AkN.A0A(c122425pZ, lValueOf);
                            C122445pb c122445pb = new C122445pb();
                            c122445pb.A01(EnumC81693qi.A1S, "type");
                            S9W s9wA00 = S9W.A00(str2, str3);
                            s9wA00.A07("type", str4);
                            B2K b2kA00 = B2K.A00(s9wA00, lA0l, str5, strA00, z);
                            C122455pc c122455pc = new C122455pc();
                            c122455pc.A01(C2KS.A0N, "type");
                            c122455pc.A02(c122435paA0A, "badging");
                            c122455pc.A02(c122445pb, "button");
                            c122455pc.A02(s9wA00, "jewel_notification");
                            AbstractC22363AkO.A1A(c122455pc, b2kA00, c122425pZ, c62112rgA0A, "ranking");
                        }
                    }
                }
                str = "jewelDataProvider";
            }
            d5q = ctn.A02;
            if (d5q == null) {
                d5q.A01();
                return;
            }
            str = "simpleUserControlBottomSheet";
        } else {
            JewelDataProvider jewelDataProvider2 = c27232Cr5.A02.A05;
            if (jewelDataProvider2 != null) {
                jewelDataProvider2.A09(c5qI, c27232Cr5.A01, c27232Cr5.A00, true);
                d5q = ctn.A02;
                if (d5q == null) {
                }
            }
            str = "jewelDataProvider";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
