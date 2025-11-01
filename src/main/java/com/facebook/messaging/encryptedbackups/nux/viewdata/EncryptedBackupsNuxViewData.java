package com.facebook.messaging.encryptedbackups.nux.viewdata;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC29061Hl;
import p000X.AbstractC42681u7;
import p000X.AbstractC43451vZ;
import p000X.AbstractC62132rj;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C18N;
import p000X.C22451Alr;
import p000X.C23J;
import p000X.C271818c;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27991DHn;
import p000X.C29047Dm9;
import p000X.CLS;
import p000X.DMR;
import p000X.InterfaceC09350Kg;
import p000X.U9X;

/* loaded from: classes6.dex */
public final class EncryptedBackupsNuxViewData {
    public U9X A00;
    public String A01;
    public final MutableLiveData A02;
    public final FbUserSession A03;
    public final C23J A04;
    public final C23J A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C = AbstractC22354AkF.A0M();
    public final MutableLiveData A0D;
    public final MutableLiveData A0E;
    public final MutableLiveData A0F;
    public final MutableLiveData A0G;

    public EncryptedBackupsNuxViewData(FbUserSession fbUserSession, Context context) {
        this.A03 = fbUserSession;
        AbstractC29061Hl.A00(context, fbUserSession, 82162);
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 66213);
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 82320);
        this.A09 = AbstractC22354AkF.A0F();
        this.A00 = (DMR) C271818c.A00(82196).get();
        this.A0B = AbstractC22354AkF.A0K();
        this.A0A = C273318u.A01(context, 101283);
        this.A08 = AbstractC22354AkF.A0E();
        this.A0E = AbstractC22352AkD.A0A();
        Boolean boolA0g = C18N.A0g();
        this.A04 = AbstractC22352AkD.A0D(boolA0g);
        this.A05 = AbstractC22352AkD.A0D(boolA0g);
        this.A0D = AbstractC22352AkD.A0A();
        this.A02 = AbstractC22352AkD.A0A();
        this.A0F = AbstractC22352AkD.A0A();
        this.A0G = AbstractC22352AkD.A0A();
        this.A01 = "";
    }

    public static final void A00(EncryptedBackupsNuxViewData encryptedBackupsNuxViewData, boolean z) {
        C23J c23j = encryptedBackupsNuxViewData.A05;
        if (AbstractC22359AkK.A1U(c23j)) {
            return;
        }
        AbstractC22357AkI.A0G(encryptedBackupsNuxViewData.A09).A01(c23j, AnonymousClass001.A0K());
        if (z) {
            boolean zA1P = AnonymousClass001.A1P(encryptedBackupsNuxViewData.A01.length(), 40);
            AbstractC22353AkE.A1C(AbstractC22357AkI.A0G(encryptedBackupsNuxViewData.A09), encryptedBackupsNuxViewData.A04, !zA1P);
            if (!zA1P) {
                AbstractC22353AkE.A1C(AbstractC22357AkI.A0G(encryptedBackupsNuxViewData.A09), c23j, false);
                return;
            }
        }
        encryptedBackupsNuxViewData.A00.AV3("RESTORE_WITH_RC_API_START");
        C27991DHn.A00(AbstractC22358AkJ.A0M(encryptedBackupsNuxViewData.A07).A0E(CLS.A0E, encryptedBackupsNuxViewData.A01, AbstractC22361AkM.A0s(encryptedBackupsNuxViewData.A0C), null, null), encryptedBackupsNuxViewData, 10);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(InterfaceC09350Kg interfaceC09350Kg, Function0 function0, long j) {
        C22451Alr c22451AlrA00;
        if (C22451Alr.A01(39, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(this, interfaceC09350Kg, 39);
            }
        }
        Object obj = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            c22451AlrA00.A01 = function0;
            c22451AlrA00.A00 = 1;
            if (AbstractC43451vZ.A01(c22451AlrA00, j) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            function0 = (Function0) c22451AlrA00.A01;
            C0AX.A01(obj);
        }
        function0.invoke();
        return C0Es.A00;
    }

    public final void A02() {
        if (AbstractC22357AkI.A0V(this.A08).A09()) {
            AbstractC22358AkJ.A0M(this.A07).A0J(C0RG.A0Y);
        }
    }

    public final void A03(LifecycleOwner lifecycleOwner, Function0 function0) {
        long jA0A = C18N.A0A(AbstractC62132rj.A03(), AbstractC22361AkM.A0b(this.A08), 36597201586687681L) * 1000;
        AbstractC42681u7.A02(null, null, new C29047Dm9(this, function0, null, 4, jA0A), AbstractC22356AkH.A13(lifecycleOwner), 3);
    }
}
