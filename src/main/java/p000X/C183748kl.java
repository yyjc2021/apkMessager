package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.OtherAttachmentData;
import com.facebook.messaging.blocking.ManageBlockingParam;
import com.facebook.messaging.model.messages.GroupPollingInfoProperties;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.8kl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C183748kl implements InterfaceC22325Ajm {
    @Override // p000X.InterfaceC21990Adn
    public void AVa(MotionEvent motionEvent) {
    }

    @Override // p000X.InterfaceC21991Ado
    public InterfaceC22329Ajq Aue(Message message) {
        return null;
    }

    @Override // p000X.InterfaceC22326Ajn
    public void Bpn(Parcelable parcelable, MotionEvent motionEvent, View view, InterfaceC22329Ajq interfaceC22329Ajq) {
        if (this instanceof C197399Rm) {
            C9OU.A06(view, ((C197399Rm) this).A02, interfaceC22329Ajq);
        }
    }

    @Override // p000X.InterfaceC21944Ad3
    public void Bps(InterfaceC22234AiC interfaceC22234AiC) {
    }

    @Override // p000X.InterfaceC21984Adh
    public void Bq2(C181488gO c181488gO) {
    }

    @Override // p000X.InterfaceC21985Adi
    public void Bq3() {
    }

    @Override // p000X.InterfaceC22115Afx
    public void BqG(C207629tF c207629tF) {
    }

    @Override // p000X.InterfaceC22115Afx
    public void BqH(C207629tF c207629tF) {
    }

    @Override // p000X.InterfaceC21986Adj
    public void Bs9(FbUserSession fbUserSession, C181488gO c181488gO) {
    }

    @Override // p000X.InterfaceC22326Ajn
    public void Buu(MotionEvent motionEvent, View view, C181488gO c181488gO) {
        if (this instanceof C197399Rm) {
            C197399Rm c197399Rm = (C197399Rm) this;
            C9OU.A05(c197399Rm.A01, c197399Rm.A02, c181488gO);
        }
    }

    @Override // p000X.InterfaceC22326Ajn
    public void C1S(InterfaceC22329Ajq interfaceC22329Ajq) {
    }

    @Override // p000X.InterfaceC22325Ajm
    public void C9P(Message message, C181488gO c181488gO) {
    }

    @Override // p000X.InterfaceC22325Ajm
    public void C9R(Message message) {
    }

    @Override // p000X.InterfaceC22325Ajm
    public void C9S() {
    }

    @Override // p000X.InterfaceC22325Ajm
    public void C9T(Message message) {
    }

    @Override // p000X.InterfaceC22325Ajm
    public void C9V(Message message) {
    }

    @Override // p000X.InterfaceC22325Ajm
    public void C9W(Message message, EnumC105054wK enumC105054wK) {
    }

    @Override // p000X.InterfaceC22325Ajm
    public void C9X(Message message) {
    }

    @Override // p000X.InterfaceC22325Ajm
    public void C9f(Message message) {
    }

    @Override // p000X.InterfaceC22325Ajm
    public void C9g(Message message) {
    }

    @Override // p000X.InterfaceC22326Ajn
    public boolean CDR(MotionEvent motionEvent, View view, InterfaceC22329Ajq interfaceC22329Ajq) {
        if (this instanceof C197399Rm) {
            return C9OU.A06(view, ((C197399Rm) this).A02, interfaceC22329Ajq);
        }
        return false;
    }

    @Override // p000X.InterfaceC22325Ajm
    public void CDh(ManageBlockingParam manageBlockingParam) {
    }

    @Override // p000X.InterfaceC22325Ajm
    public void CFn(C197449Rs c197449Rs) {
    }

    @Override // p000X.InterfaceC21993Adq
    public void CIJ(AbstractC48312Ay abstractC48312Ay) {
    }

    @Override // p000X.InterfaceC22325Ajm
    public void CIl(OtherAttachmentData otherAttachmentData) {
    }

    @Override // p000X.InterfaceC21987Adk
    public void CIy(FbUserSession fbUserSession, Message message) {
    }

    @Override // p000X.InterfaceC22016AeE
    public void CJX(CurrencyAmount currencyAmount) {
    }

    @Override // p000X.InterfaceC22117Afz
    public void CJp(ImageAttachmentData imageAttachmentData, C181488gO c181488gO) {
    }

    @Override // p000X.InterfaceC21988Adl
    public void CL9(GroupPollingInfoProperties groupPollingInfoProperties) {
    }

    @Override // p000X.InterfaceC22116Afy
    public View CLt(Rect rect, View view) {
        return null;
    }

    @Override // p000X.InterfaceC21989Adm
    public void CO2(C181488gO c181488gO, Capabilities capabilities) {
    }

    @Override // p000X.InterfaceC30123E9j
    public void CPM(C181488gO c181488gO) {
    }

    @Override // p000X.InterfaceC30123E9j
    public void CPN(C181488gO c181488gO) {
    }

    @Override // p000X.InterfaceC21994Adr
    public void CQn(Message message) {
    }

    @Override // p000X.InterfaceC21992Adp
    public void CTV(View view, Message message, ThreadSummary threadSummary) {
    }

    @Override // p000X.InterfaceC22116Afy
    public void CUA(Share share) {
    }

    @Override // p000X.InterfaceC22325Ajm
    public void CUS() {
    }

    @Override // p000X.InterfaceC21980Add
    public void CWX(Context context, C0X0 c0x0, FbUserSession fbUserSession, C181488gO c181488gO, Capabilities capabilities) {
    }

    @Override // p000X.InterfaceC22118Ag0
    public void CdS(Message message, int i) {
    }

    @Override // p000X.InterfaceC22325Ajm
    public void Cdc(C142326lE c142326lE) {
    }

    @Override // p000X.InterfaceC22325Ajm
    public void Cdd(C142326lE c142326lE) {
    }

    @Override // p000X.InterfaceC22217Ahu
    public void Ce1(C208919wN c208919wN) {
    }

    @Override // p000X.InterfaceC22217Ahu
    public void Ce2(C208919wN c208919wN) {
    }

    @Override // p000X.InterfaceC22217Ahu
    public void Ce3(String str) {
    }

    @Override // p000X.InterfaceC22217Ahu
    public void Ce4(String str) {
    }

    @Override // p000X.InterfaceC22217Ahu
    public void Ce6(String str) {
    }

    @Override // p000X.InterfaceC162627j2
    public void CrZ(View view, UserKey userKey) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC22117Afz
    public void D5N(InterfaceC187048r6 interfaceC187048r6) {
    }

    @Override // p000X.InterfaceC22118Ag0
    public void D6Z(InterfaceC187048r6 interfaceC187048r6) {
    }
}
