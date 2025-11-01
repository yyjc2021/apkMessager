package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbpay.w3c.api.FbW3CGraphApi;
import com.facebook.fbpay.w3c.api.FbW3CGraphApi$performDemaskCardQuery$2;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.fbpay.w3c.security.SecurityProviderEphemeral;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.DlZ */
/* loaded from: classes6.dex */
public final class C29020DlZ extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1440$t;
    public int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final boolean A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29020DlZ(Object obj, Object obj2, Object obj3, String str, String str2, String str3, String str4, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z) {
        super(2, interfaceC09350Kg);
        this.f1440$t = i;
        this.A03 = obj;
        this.A06 = str;
        this.A07 = str2;
        this.A05 = str3;
        this.A04 = str4;
        this.A01 = obj2;
        this.A08 = z;
        this.A02 = obj3;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        String str;
        String str2;
        String str3;
        String str4;
        Object obj2;
        boolean z;
        Object obj3;
        int i;
        int i2 = this.f1440$t;
        Object obj4 = this.A03;
        if (i2 != 0) {
            obj2 = this.A01;
            str4 = this.A04;
            obj3 = this.A02;
            str2 = this.A07;
            str3 = this.A05;
            str = this.A06;
            z = this.A08;
            i = 1;
        } else {
            str = this.A06;
            str2 = this.A07;
            str3 = this.A05;
            str4 = this.A04;
            obj2 = this.A01;
            z = this.A08;
            obj3 = this.A02;
            i = 0;
        }
        return new C29020DlZ(obj4, obj2, obj3, str, str2, str3, str4, interfaceC09350Kg, i, z);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29020DlZ) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objA00 = obj;
        if (this.f1440$t != 0) {
            C0AY c0ay = C0AY.A02;
            int i = this.A00;
            if (i == 0) {
                C0AX.A01(obj);
                AiBotCreationViewModel aiBotCreationViewModel = (AiBotCreationViewModel) this.A03;
                aiBotCreationViewModel.A0a.D60(DK4.A00);
                C26186CWx c26186CWx = aiBotCreationViewModel.A08;
                Context contextA00 = AiBotCreationViewModel.A00(aiBotCreationViewModel);
                C03R c03r = (C03R) this.A01;
                String str = this.A04;
                List list = (List) this.A02;
                String str2 = this.A07;
                String str3 = this.A05;
                String str4 = this.A06;
                boolean z = this.A08;
                this.A00 = 1;
                objA00 = c26186CWx.A01.A04(contextA00, c26186CWx.A00, str, str2, str3, str4, list, c03r, this, z);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else if (i != 1) {
                C0AX.A01(obj);
            } else {
                C0AX.A01(obj);
            }
            AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
            C29038Dm0 c29038Dm0 = new C29038Dm0(objA00, this.A03, null, 24);
            this.A00 = 2;
            if (AbstractC42681u7.A00(this, abstractC63382trA00, c29038Dm0) == c0ay) {
                return c0ay;
            }
        } else {
            C0AY c0ay2 = C0AY.A02;
            int i2 = this.A00;
            try {
                if (i2 == 0) {
                    C0AX.A01(obj);
                    SettableFuture settableFutureA02 = FbW3CGraphApi.A02((FbW3CGraphApi) this.A03, this.A06, this.A07, this.A05, this.A04);
                    this.A00 = 1;
                    objA00 = C5L7.A00(settableFutureA02, this);
                    if (objA00 == c0ay2) {
                        return c0ay2;
                    }
                } else if (i2 != 1) {
                    C0AX.A01(obj);
                    ((SettableFuture) this.A02).set((String) objA00);
                } else {
                    C0AX.A01(obj);
                }
                FbW3CGraphApi fbW3CGraphApi = (FbW3CGraphApi) this.A03;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                String str5 = this.A05;
                SecurityProviderEphemeral securityProviderEphemeral = (SecurityProviderEphemeral) fbW3CGraphApi.A07.A00;
                C24750yX.A0K(securityProviderEphemeral, "null cannot be cast to non-null type com.fbpay.w3c.security.SecurityProviderEphemeral");
                String str6 = this.A06;
                String str7 = this.A04;
                boolean z2 = this.A08;
                this.A00 = 2;
                objA00 = AbstractC42681u7.A00(this, AbstractC22353AkE.A14(), new FbW3CGraphApi$performDemaskCardQuery$2(fbUserSession, fbW3CGraphApi, securityProviderEphemeral, str5, str6, "$e2ee", str7, (String) objA00, null, z2));
                if (objA00 == c0ay2) {
                    return c0ay2;
                }
                ((SettableFuture) this.A02).set((String) objA00);
            } catch (Exception e) {
                ((AbstractC62992t9) this.A02).setException(e);
            }
        }
        return C0Es.A00;
    }
}
