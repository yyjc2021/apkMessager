package com.facebook.messaging.search.messages.repository;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.AbstractC22355AkG;
import p000X.AbstractC34228GDo;
import p000X.AnonymousClass001;
import p000X.AnonymousClass575;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0WC;
import p000X.C17700kr;
import p000X.C1C4;
import p000X.C24750yX;
import p000X.C29007Dkx;
import p000X.C41331rM;
import p000X.C44811xz;
import p000X.ECF;
import p000X.GE7;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC36409HRj;
import p000X.InterfaceC43091uq;

/* loaded from: classes7.dex */
public final class UniversalMessageSearchRepositoryImpl extends AbstractC34228GDo {
    public FbUserSession A00;
    public C44811xz A01;
    public C41331rM A02;
    public InterfaceC36409HRj A03;
    public InterfaceC36409HRj A04;
    public GE7 A05;
    public String A06;
    public boolean A07;
    public boolean A08;

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0094, code lost:
    
        if (r5 == r3) goto L103;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00cd A[LOOP:1: B:114:0x00c7->B:116:0x00cd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00da A[LOOP:2: B:117:0x00d4->B:119:0x00da, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(UniversalMessageSearchRepositoryImpl universalMessageSearchRepositoryImpl, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        List list;
        List list2;
        List list3;
        int i;
        int i2;
        Iterator<E> it;
        MessageSearchThreadModel messageSearchThreadModel;
        MessageSearchThreadModel messageSearchThreadModel2;
        if (C29007Dkx.A03(40, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i3 = c29007Dkx.A00;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i3 - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(universalMessageSearchRepositoryImpl, interfaceC09350Kg, 40);
            }
        }
        Object objClB = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i4 = c29007Dkx.A00;
        boolean z = true;
        if (i4 == 0) {
            C0AX.A01(objClB);
            if (!universalMessageSearchRepositoryImpl.A07) {
                list = C17700kr.A00;
                if (universalMessageSearchRepositoryImpl.A08) {
                    list2 = list;
                    list3 = C17700kr.A00;
                    C0WC c0wc = ((AbstractC34228GDo) universalMessageSearchRepositoryImpl).A07;
                    if (!universalMessageSearchRepositoryImpl.A03.Ar5()) {
                    }
                    AbstractC22355AkG.A1W(c0wc, z);
                    AbstractC22355AkG.A1W(((AbstractC34228GDo) universalMessageSearchRepositoryImpl).A08, false);
                    ImmutableList.Builder builder = ImmutableList.builder();
                    i = 0;
                    i2 = 0;
                    while (i < list2.size()) {
                    }
                    while (i < list2.size()) {
                    }
                    while (i2 < list3.size()) {
                    }
                    ImmutableList immutableListA01 = C1C4.A01(builder);
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    it = immutableListA01.iterator();
                    int i5 = 0;
                    while (it.hasNext()) {
                    }
                    universalMessageSearchRepositoryImpl.A0A.D60(builder2.build());
                    return C0Es.A00;
                }
                InterfaceC43091uq interfaceC43091uqAzr = universalMessageSearchRepositoryImpl.A04.Azr();
                C29007Dkx.A00(universalMessageSearchRepositoryImpl, list, c29007Dkx, 2);
                Object objClB2 = interfaceC43091uqAzr.ClB(c29007Dkx);
                if (objClB2 != c0ay) {
                    list2 = list;
                    objClB = objClB2;
                    list3 = (List) objClB;
                    C0WC c0wc2 = ((AbstractC34228GDo) universalMessageSearchRepositoryImpl).A07;
                    if (!universalMessageSearchRepositoryImpl.A03.Ar5()) {
                        z = false;
                    }
                    AbstractC22355AkG.A1W(c0wc2, z);
                    AbstractC22355AkG.A1W(((AbstractC34228GDo) universalMessageSearchRepositoryImpl).A08, false);
                    ImmutableList.Builder builder3 = ImmutableList.builder();
                    i = 0;
                    i2 = 0;
                    while (i < list2.size()) {
                        messageSearchThreadModel = (MessageSearchThreadModel) list2.get(i);
                        messageSearchThreadModel2 = (MessageSearchThreadModel) list3.get(i2);
                        if (messageSearchThreadModel.A01 < messageSearchThreadModel2.A01) {
                        }
                    }
                    while (i < list2.size()) {
                    }
                    while (i2 < list3.size()) {
                    }
                    ImmutableList immutableListA012 = C1C4.A01(builder3);
                    ImmutableList.Builder builder22 = ImmutableList.builder();
                    it = immutableListA012.iterator();
                    int i52 = 0;
                    while (it.hasNext()) {
                    }
                    universalMessageSearchRepositoryImpl.A0A.D60(builder22.build());
                    return C0Es.A00;
                }
                return c0ay;
            }
            InterfaceC43091uq interfaceC43091uqAzr2 = universalMessageSearchRepositoryImpl.A03.Azr();
            c29007Dkx.A01 = universalMessageSearchRepositoryImpl;
            c29007Dkx.A00 = 1;
            objClB = interfaceC43091uqAzr2.ClB(c29007Dkx);
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    throw AnonymousClass001.A0N();
                }
                list2 = (List) c29007Dkx.A02;
                universalMessageSearchRepositoryImpl = (UniversalMessageSearchRepositoryImpl) c29007Dkx.A01;
                C0AX.A01(objClB);
                list3 = (List) objClB;
                C0WC c0wc22 = ((AbstractC34228GDo) universalMessageSearchRepositoryImpl).A07;
                if (!universalMessageSearchRepositoryImpl.A03.Ar5() && !universalMessageSearchRepositoryImpl.A04.Ar5()) {
                    z = false;
                }
                AbstractC22355AkG.A1W(c0wc22, z);
                AbstractC22355AkG.A1W(((AbstractC34228GDo) universalMessageSearchRepositoryImpl).A08, false);
                ImmutableList.Builder builder32 = ImmutableList.builder();
                i = 0;
                i2 = 0;
                while (i < list2.size() && i2 < list3.size()) {
                    messageSearchThreadModel = (MessageSearchThreadModel) list2.get(i);
                    messageSearchThreadModel2 = (MessageSearchThreadModel) list3.get(i2);
                    if (messageSearchThreadModel.A01 < messageSearchThreadModel2.A01) {
                        builder32.add((Object) messageSearchThreadModel);
                        i++;
                    } else {
                        builder32.add((Object) messageSearchThreadModel2);
                        i2++;
                    }
                }
                while (i < list2.size()) {
                    ECF.A1V(builder32, list2, i);
                    i++;
                }
                while (i2 < list3.size()) {
                    ECF.A1V(builder32, list3, i2);
                    i2++;
                }
                ImmutableList immutableListA0122 = C1C4.A01(builder32);
                ImmutableList.Builder builder222 = ImmutableList.builder();
                it = immutableListA0122.iterator();
                int i522 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i6 = i522 + 1;
                    if (i522 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    GE7 ge7 = universalMessageSearchRepositoryImpl.A05;
                    String str = universalMessageSearchRepositoryImpl.A06;
                    AnonymousClass575 anonymousClass575A03 = ge7.A03(universalMessageSearchRepositoryImpl.A01, (MessageSearchThreadModel) next, C0RG.A0C, str, i522);
                    C24750yX.A0C(anonymousClass575A03);
                    builder222.add((Object) anonymousClass575A03);
                    i522 = i6;
                }
                universalMessageSearchRepositoryImpl.A0A.D60(builder222.build());
                return C0Es.A00;
            }
            universalMessageSearchRepositoryImpl = (UniversalMessageSearchRepositoryImpl) c29007Dkx.A01;
            C0AX.A01(objClB);
        }
        list = (List) objClB;
        if (universalMessageSearchRepositoryImpl.A08) {
        }
    }
}
