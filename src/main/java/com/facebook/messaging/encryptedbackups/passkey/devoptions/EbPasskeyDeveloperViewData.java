package com.facebook.messaging.encryptedbackups.passkey.devoptions;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeySetupApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC43451vZ;
import p000X.AnonymousClass001;
import p000X.BVW;
import p000X.BVX;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C18N;
import p000X.C21y;
import p000X.C22451Alr;
import p000X.C22I;
import p000X.C23227AzL;
import p000X.C26063CQg;
import p000X.C273418w;
import p000X.C28111DMj;
import p000X.C28114DMm;
import p000X.C29007Dkx;
import p000X.C93844aN;
import p000X.CLS;
import p000X.CP8;
import p000X.CZH;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17500kW;
import p000X.InterfaceC43091uq;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class EbPasskeyDeveloperViewData {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public InterfaceC43091uq A07;
    public InterfaceC43091uq A08;
    public InterfaceC17500kW A09;
    public InterfaceC17500kW A0A;

    /* JADX WARN: Removed duplicated region for block: B:44:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(Context context, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        EbPasskeyDeveloperViewData ebPasskeyDeveloperViewData;
        Object bvx;
        if (C22451Alr.A01(42, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(this, interfaceC09350Kg, 42);
            }
        }
        Object objA01 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            C273418w.A0G(this.A04);
            c22451AlrA00.A01 = this;
            c22451AlrA00.A00 = 1;
            objA01 = EbPasskeySetupApi.A01(context, null, c22451AlrA00);
            if (objA01 == c0ay) {
                return c0ay;
            }
            ebPasskeyDeveloperViewData = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2 && i2 != 3) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                return C0Es.A00;
            }
            ebPasskeyDeveloperViewData = (EbPasskeyDeveloperViewData) c22451AlrA00.A01;
            C0AX.A01(objA01);
        }
        InterfaceC43091uq interfaceC43091uq = ebPasskeyDeveloperViewData.A07;
        if (objA01 != null) {
            bvx = C28111DMj.A00;
            c22451AlrA00.A01 = null;
            c22451AlrA00.A00 = 2;
        } else {
            bvx = new BVX(null, 0);
            c22451AlrA00.A01 = null;
            c22451AlrA00.A00 = 3;
        }
        if (interfaceC43091uq.Cuo(bvx, c22451AlrA00) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x00f3, code lost:
    
        if (r1 == r6) goto L100;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0114 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00c2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00d6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x00c5 -> B:96:0x00d0). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        EbPasskeyDeveloperViewData ebPasskeyDeveloperViewData;
        Iterator it;
        int i;
        InterfaceC43091uq interfaceC43091uq;
        C28114DMm c28114DMm;
        CP8 cp8;
        if (C29007Dkx.A03(15, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i2 = c29007Dkx.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(this, interfaceC09350Kg, 15);
            }
        }
        Object objA01 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        switch (c29007Dkx.A00) {
            case 0:
                C0AX.A01(objA01);
                C22I c22iA07 = AbstractC22358AkJ.A0M(this.A01).A07();
                c29007Dkx.A01 = this;
                c29007Dkx.A00 = 1;
                objA01 = CompletableFutureExtensionsKt.A00(c22iA07, c29007Dkx);
                if (objA01 != c0ay) {
                    ebPasskeyDeveloperViewData = this;
                    cp8 = (CP8) objA01;
                    if (cp8 instanceof C93844aN) {
                        InterfaceC43091uq interfaceC43091uq2 = ebPasskeyDeveloperViewData.A07;
                        Exception exc = new Exception("Failed to fetch VD");
                        BVW bvw = new BVW();
                        bvw.A00 = exc;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c29007Dkx.A01 = ebPasskeyDeveloperViewData;
                        i = 5;
                        c28114DMm = bvw;
                        interfaceC43091uq = interfaceC43091uq2;
                        c29007Dkx.A00 = i;
                        if (interfaceC43091uq.Cuo(c28114DMm, c29007Dkx) == c0ay) {
                        }
                        c29007Dkx.A01 = ebPasskeyDeveloperViewData;
                        c29007Dkx.A00 = 6;
                        if (AbstractC43451vZ.A01(c29007Dkx, 2000L) == c0ay) {
                        }
                        ((C21y) C273418w.A0D(ebPasskeyDeveloperViewData.A05)).A05("EbPasskeyDeveloperViewData");
                        return C0Es.A00;
                    }
                    List list = ((C26063CQg) ((C93844aN) cp8).A00).A00;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj : list) {
                        if (((CZH) obj).A00 == CLS.A0F) {
                            arrayListA0t.add(obj);
                        }
                    }
                    it = arrayListA0t.iterator();
                    if (it.hasNext()) {
                        C22I c22iA0F = AbstractC22358AkJ.A0M(ebPasskeyDeveloperViewData.A01).A0F(((CZH) it.next()).A05);
                        c29007Dkx.A01 = ebPasskeyDeveloperViewData;
                        c29007Dkx.A02 = it;
                        c29007Dkx.A00 = 2;
                        objA01 = CompletableFutureExtensionsKt.A01(c22iA0F, c29007Dkx);
                        break;
                    }
                    InterfaceC43091uq interfaceC43091uq3 = ebPasskeyDeveloperViewData.A07;
                    C28114DMm c28114DMm2 = C28114DMm.A00;
                    c29007Dkx.A01 = ebPasskeyDeveloperViewData;
                    c29007Dkx.A02 = null;
                    i = 3;
                    c28114DMm = c28114DMm2;
                    interfaceC43091uq = interfaceC43091uq3;
                    c29007Dkx.A00 = i;
                    if (interfaceC43091uq.Cuo(c28114DMm, c29007Dkx) == c0ay) {
                        return c0ay;
                    }
                    c29007Dkx.A01 = ebPasskeyDeveloperViewData;
                    c29007Dkx.A00 = 6;
                    if (AbstractC43451vZ.A01(c29007Dkx, 2000L) == c0ay) {
                        return c0ay;
                    }
                    ((C21y) C273418w.A0D(ebPasskeyDeveloperViewData.A05)).A05("EbPasskeyDeveloperViewData");
                    return C0Es.A00;
                }
                return c0ay;
            case 1:
                ebPasskeyDeveloperViewData = (EbPasskeyDeveloperViewData) c29007Dkx.A01;
                C0AX.A01(objA01);
                cp8 = (CP8) objA01;
                if (cp8 instanceof C93844aN) {
                }
                break;
            case 2:
                it = (Iterator) c29007Dkx.A02;
                ebPasskeyDeveloperViewData = (EbPasskeyDeveloperViewData) c29007Dkx.A01;
                C0AX.A01(objA01);
                CP8 cp82 = (CP8) objA01;
                if (!(cp82 instanceof C23227AzL)) {
                    if (!(cp82 instanceof C93844aN)) {
                        throw C18N.A16();
                    }
                    if (it.hasNext()) {
                    }
                    InterfaceC43091uq interfaceC43091uq32 = ebPasskeyDeveloperViewData.A07;
                    C28114DMm c28114DMm22 = C28114DMm.A00;
                    c29007Dkx.A01 = ebPasskeyDeveloperViewData;
                    c29007Dkx.A02 = null;
                    i = 3;
                    c28114DMm = c28114DMm22;
                    interfaceC43091uq = interfaceC43091uq32;
                    c29007Dkx.A00 = i;
                    if (interfaceC43091uq.Cuo(c28114DMm, c29007Dkx) == c0ay) {
                    }
                    c29007Dkx.A01 = ebPasskeyDeveloperViewData;
                    c29007Dkx.A00 = 6;
                    if (AbstractC43451vZ.A01(c29007Dkx, 2000L) == c0ay) {
                    }
                    ((C21y) C273418w.A0D(ebPasskeyDeveloperViewData.A05)).A05("EbPasskeyDeveloperViewData");
                    return C0Es.A00;
                }
                Exception exc2 = ((C23227AzL) cp82).A00;
                if (exc2 != null) {
                    InterfaceC43091uq interfaceC43091uq4 = ebPasskeyDeveloperViewData.A07;
                    BVW bvw2 = new BVW();
                    bvw2.A00 = exc2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c29007Dkx.A01 = ebPasskeyDeveloperViewData;
                    c29007Dkx.A02 = null;
                    i = 4;
                    c28114DMm = bvw2;
                    interfaceC43091uq = interfaceC43091uq4;
                } else {
                    InterfaceC43091uq interfaceC43091uq322 = ebPasskeyDeveloperViewData.A07;
                    C28114DMm c28114DMm222 = C28114DMm.A00;
                    c29007Dkx.A01 = ebPasskeyDeveloperViewData;
                    c29007Dkx.A02 = null;
                    i = 3;
                    c28114DMm = c28114DMm222;
                    interfaceC43091uq = interfaceC43091uq322;
                }
                c29007Dkx.A00 = i;
                if (interfaceC43091uq.Cuo(c28114DMm, c29007Dkx) == c0ay) {
                }
                c29007Dkx.A01 = ebPasskeyDeveloperViewData;
                c29007Dkx.A00 = 6;
                if (AbstractC43451vZ.A01(c29007Dkx, 2000L) == c0ay) {
                }
                ((C21y) C273418w.A0D(ebPasskeyDeveloperViewData.A05)).A05("EbPasskeyDeveloperViewData");
                return C0Es.A00;
            case 3:
            case 4:
            case 5:
                ebPasskeyDeveloperViewData = (EbPasskeyDeveloperViewData) c29007Dkx.A01;
                C0AX.A01(objA01);
                c29007Dkx.A01 = ebPasskeyDeveloperViewData;
                c29007Dkx.A00 = 6;
                if (AbstractC43451vZ.A01(c29007Dkx, 2000L) == c0ay) {
                }
                ((C21y) C273418w.A0D(ebPasskeyDeveloperViewData.A05)).A05("EbPasskeyDeveloperViewData");
                return C0Es.A00;
            case 6:
                ebPasskeyDeveloperViewData = (EbPasskeyDeveloperViewData) c29007Dkx.A01;
                C0AX.A01(objA01);
                ((C21y) C273418w.A0D(ebPasskeyDeveloperViewData.A05)).A05("EbPasskeyDeveloperViewData");
                return C0Es.A00;
            default:
                throw AnonymousClass001.A0N();
        }
    }
}
