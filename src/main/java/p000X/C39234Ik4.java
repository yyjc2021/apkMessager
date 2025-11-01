package p000X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.attachments.generic.model.LogoImage;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachment;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachmentItem;
import com.facebook.messaging.business.attachments.generic.views.PlatformGenericAttachmentItemView;
import com.facebook.messaging.business.common.calltoaction.CallToActionContainerView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomRelativeLayout;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Ik4, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39234Ik4 extends CustomRelativeLayout implements InterfaceC22007Ae4 {
    public J7W A00;
    public PlatformGenericAttachment A01;
    public InterfaceC187018r0 A02;
    public final C43961wV A03;
    public final C43961wV A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39234Ik4(Context context) {
        super(context, null, 0);
        if (context == null) {
            throw AnonymousClass001.A0O();
        }
        J7W j7w = (J7W) AbstractC272018e.A07(AbstractC93734aB.A0B(this), 66742);
        this.A00 = j7w;
        if (j7w == null) {
            throw AnonymousClass001.A0O();
        }
        j7w.A02 = new KEA(this, 3);
        A0D(C01932._name_removed__res_0x7f1e05ad);
        View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b11bf);
        C24750yX.A0K(viewA02, "null cannot be cast to non-null type android.view.ViewStub");
        this.A03 = C43961wV.A00((ViewStub) viewA02);
        this.A04 = AbstractC36439HSu.A0e(this, R.id._name_removed__res_0x7f0b11a5);
    }

    public final void A0E(PlatformGenericAttachment platformGenericAttachment) {
        this.A01 = platformGenericAttachment;
        C43961wV c43961wV = this.A03;
        c43961wV.A03();
        C43961wV c43961wV2 = this.A04;
        c43961wV2.A03();
        PlatformGenericAttachment platformGenericAttachment2 = this.A01;
        if (platformGenericAttachment2 != null) {
            if (platformGenericAttachment2.A01 != null) {
                c43961wV2.A04();
                PlatformGenericAttachmentItemView platformGenericAttachmentItemView = (PlatformGenericAttachmentItemView) AbstractC93744aC.A09(c43961wV2);
                PlatformGenericAttachmentItem platformGenericAttachmentItem = platformGenericAttachment2.A01;
                ImmutableList immutableList = platformGenericAttachment2.A02;
                LogoImage logoImage = platformGenericAttachment2.A00;
                String str = platformGenericAttachment2.A03;
                C24750yX.A0G(platformGenericAttachmentItem, 0);
                platformGenericAttachmentItemView.A02 = str;
                platformGenericAttachmentItemView.A0H(logoImage, platformGenericAttachmentItem, immutableList);
                return;
            }
            if (platformGenericAttachment2.A02.isEmpty()) {
                return;
            }
            c43961wV.A04();
            CallToActionContainerView callToActionContainerView = (CallToActionContainerView) AbstractC93744aC.A09(c43961wV);
            ImmutableList immutableList2 = platformGenericAttachment2.A02;
            String str2 = platformGenericAttachment2.A04;
            EnumC32459FLb enumC32459FLb = EnumC32459FLb.A0N;
            String str3 = platformGenericAttachment2.A03;
            if (str3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C24750yX.A0I(immutableList2, str2);
            callToActionContainerView.A03 = str3;
            callToActionContainerView.A0H(enumC32459FLb, str2, immutableList2);
        }
    }

    @Override // p000X.InterfaceC22007Ae4
    public void D6v(FbUserSession fbUserSession, InterfaceC187018r0 interfaceC187018r0) {
        this.A02 = interfaceC187018r0;
        FbUserSession fbUserSessionA0H = AbstractC36439HSu.A0H(this);
        C43961wV c43961wV = this.A04;
        if (!c43961wV.A06()) {
            c43961wV = this.A03;
            if (!c43961wV.A06()) {
                return;
            }
        }
        AbstractC36440HSv.A10(fbUserSessionA0H, interfaceC187018r0, c43961wV);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        J7W j7w = this.A00;
        if (j7w != null) {
            return j7w.A00(motionEvent) || super.onInterceptTouchEvent(motionEvent);
        }
        throw AnonymousClass001.A0O();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(-1197223858);
        C24750yX.A0G(motionEvent, 0);
        J7W j7w = this.A00;
        if (j7w == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A0B(243714063, iA05);
            throw illegalStateExceptionA0O;
        }
        if (motionEvent.getAction() == 0) {
            j7w.A03 = false;
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C0DX.A0B(-2136911169, iA05);
        return zOnTouchEvent;
    }
}
