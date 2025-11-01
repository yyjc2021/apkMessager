package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.messages.GroupPollingInfoProperties;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.94E, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C94E implements InterfaceC22327Ajo {
    public InterfaceC22327Ajo A00;

    @Override // p000X.InterfaceC21990Adn
    public void AVa(MotionEvent motionEvent) {
        this.A00.AVa(motionEvent);
    }

    @Override // p000X.InterfaceC21991Ado
    public InterfaceC22329Ajq Aue(Message message) {
        return this.A00.Aue(message);
    }

    @Override // p000X.InterfaceC21984Adh
    public void Bq2(C181488gO c181488gO) {
        this.A00.Bq2(c181488gO);
    }

    @Override // p000X.InterfaceC22115Afx
    public void BqG(C207629tF c207629tF) {
        this.A00.BqG(c207629tF);
    }

    @Override // p000X.InterfaceC22115Afx
    public void BqH(C207629tF c207629tF) {
        this.A00.BqH(c207629tF);
    }

    @Override // p000X.InterfaceC21986Adj
    public void Bs9(FbUserSession fbUserSession, C181488gO c181488gO) {
        this.A00.Bs9(fbUserSession, c181488gO);
    }

    @Override // p000X.InterfaceC21993Adq
    public void CIJ(AbstractC48312Ay abstractC48312Ay) {
        this.A00.CIJ(abstractC48312Ay);
    }

    @Override // p000X.InterfaceC21987Adk
    public void CIy(FbUserSession fbUserSession, Message message) {
        this.A00.CIy(fbUserSession, message);
    }

    @Override // p000X.InterfaceC22117Afz
    public void CJp(ImageAttachmentData imageAttachmentData, C181488gO c181488gO) {
        this.A00.CJp(imageAttachmentData, c181488gO);
    }

    @Override // p000X.InterfaceC21988Adl
    public void CL9(GroupPollingInfoProperties groupPollingInfoProperties) {
        this.A00.CL9(groupPollingInfoProperties);
    }

    @Override // p000X.InterfaceC22116Afy
    public View CLt(Rect rect, View view) {
        return this.A00.CLt(rect, view);
    }

    @Override // p000X.InterfaceC21989Adm
    public void CO2(C181488gO c181488gO, Capabilities capabilities) {
        this.A00.CO2(c181488gO, capabilities);
    }

    @Override // p000X.InterfaceC21992Adp
    public void CTV(View view, Message message, ThreadSummary threadSummary) {
        this.A00.CTV(view, message, threadSummary);
    }

    @Override // p000X.InterfaceC22116Afy
    public void CUA(Share share) {
        this.A00.CUA(share);
    }

    @Override // p000X.InterfaceC21980Add
    public void CWX(Context context, C0X0 c0x0, FbUserSession fbUserSession, C181488gO c181488gO, Capabilities capabilities) {
        this.A00.CWX(context, c0x0, fbUserSession, c181488gO, capabilities);
    }

    @Override // p000X.InterfaceC22118Ag0
    public void CdS(Message message, int i) {
        this.A00.CdS(message, i);
    }

    @Override // p000X.InterfaceC22217Ahu
    public void Ce1(C208919wN c208919wN) {
        this.A00.Ce1(c208919wN);
    }

    @Override // p000X.InterfaceC22217Ahu
    public void Ce2(C208919wN c208919wN) {
        this.A00.Ce2(c208919wN);
    }

    @Override // p000X.InterfaceC22217Ahu
    public void Ce3(String str) {
        this.A00.Ce3(str);
    }

    @Override // p000X.InterfaceC22217Ahu
    public void Ce4(String str) {
        this.A00.Ce4(str);
    }

    @Override // p000X.InterfaceC22217Ahu
    public void Ce6(String str) {
        this.A00.Ce6(str);
    }

    @Override // p000X.InterfaceC162627j2
    public void CrZ(View view, UserKey userKey) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC22117Afz
    public void D5N(InterfaceC187048r6 interfaceC187048r6) {
        this.A00.D5N(interfaceC187048r6);
    }

    @Override // p000X.InterfaceC22118Ag0
    public void D6Z(InterfaceC187048r6 interfaceC187048r6) {
        this.A00.D6Z(interfaceC187048r6);
    }
}
