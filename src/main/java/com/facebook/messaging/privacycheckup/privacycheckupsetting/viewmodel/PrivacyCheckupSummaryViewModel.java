package com.facebook.messaging.privacycheckup.privacycheckupsetting.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC07270Ab;
import p000X.AbstractC22352AkD;
import p000X.AnonymousClass001;
import p000X.C07370Ao;
import p000X.C07380Ap;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Am;
import p000X.C0Es;
import p000X.C0MK;
import p000X.C0RG;
import p000X.C0VW;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C22589Ao8;
import p000X.C24750yX;
import p000X.C27637Cz4;
import p000X.C29008Dky;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC12030Wt;
import p000X.InterfaceC12090Wz;
import p000X.InterfaceC30147EAh;

/* loaded from: classes6.dex */
public final class PrivacyCheckupSummaryViewModel extends ViewModel {
    public final FbUserSession A00;
    public final C27637Cz4 A01;
    public final InterfaceC12030Wt A02;
    public final C0WC A03;
    public final InterfaceC12090Wz A04;
    public final InterfaceC12090Wz A05;
    public final C0WF A06;
    public final Map A07;
    public final InterfaceC12030Wt A08;

    public PrivacyCheckupSummaryViewModel(FbUserSession fbUserSession, C27637Cz4 c27637Cz4) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = c27637Cz4;
        C0VW c0vwA00 = AbstractC07270Ab.A00(C17700kr.A00);
        this.A03 = c0vwA00;
        this.A06 = AbstractC22352AkD.A0z(c0vwA00);
        Integer num = C0RG.A00;
        C07370Ao c07370AoA00 = C0Am.A00(num, 0, 0);
        this.A02 = c07370AoA00;
        this.A04 = new C07380Ap(null, c07370AoA00);
        C07370Ao c07370AoA002 = C0Am.A00(num, 0, 0);
        this.A08 = c07370AoA002;
        this.A05 = new C07380Ap(null, c07370AoA002);
        this.A07 = C18N.A10();
        C22589Ao8.A09(this, ViewModelKt.getViewModelScope(this), 40);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0090  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0057 -> B:38:0x0032). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0061 -> B:38:0x0032). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x007f -> B:38:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(PrivacyCheckupSummaryViewModel privacyCheckupSummaryViewModel, List list, InterfaceC09350Kg interfaceC09350Kg) {
        C29008Dky c29008Dky;
        Iterator it;
        if (C29008Dky.A02(20, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(privacyCheckupSummaryViewModel, interfaceC09350Kg, 20);
            }
        }
        Object obj = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            it = list.iterator();
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            Object objBDI = c29008Dky.A04;
            InterfaceC30147EAh interfaceC30147EAh = (InterfaceC30147EAh) c29008Dky.A03;
            it = (Iterator) c29008Dky.A02;
            privacyCheckupSummaryViewModel = (PrivacyCheckupSummaryViewModel) c29008Dky.A01;
            C0AX.A01(obj);
            privacyCheckupSummaryViewModel.A07.put(objBDI, Boolean.valueOf(interfaceC30147EAh.AuR()));
            if (it.hasNext()) {
                interfaceC30147EAh = (InterfaceC30147EAh) it.next();
                objBDI = interfaceC30147EAh.BDI();
                Boolean bool = (Boolean) privacyCheckupSummaryViewModel.A07.get(objBDI);
                if (bool != null && bool.booleanValue() != interfaceC30147EAh.AuR()) {
                    InterfaceC12030Wt interfaceC12030Wt = privacyCheckupSummaryViewModel.A08;
                    C0MK c0mk = new C0MK(interfaceC30147EAh.BDI(), bool, Boolean.valueOf(interfaceC30147EAh.AuR()));
                    c29008Dky.A01 = privacyCheckupSummaryViewModel;
                    C29008Dky.A00(it, interfaceC30147EAh, objBDI, c29008Dky, 1);
                    if (interfaceC12030Wt.emit(c0mk, c29008Dky) == c0ay) {
                        return c0ay;
                    }
                }
                privacyCheckupSummaryViewModel.A07.put(objBDI, Boolean.valueOf(interfaceC30147EAh.AuR()));
                if (it.hasNext()) {
                    return C0Es.A00;
                }
            }
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.A01.A00();
    }
}
