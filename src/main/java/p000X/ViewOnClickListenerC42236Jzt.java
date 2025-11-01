package p000X;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachmentItem;
import com.facebook.messaging.business.commerce.model.retail.CommerceBubbleModel;
import com.facebook.messaging.business.commerce.model.retail.CommerceData;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.model.business.MessageSuggestedReply;

/* renamed from: X.Jzt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42236Jzt implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2309$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public ViewOnClickListenerC42236Jzt(int i, Object obj, Object obj2, Object obj3) {
        this.f2309$t = i;
        this.A00 = obj3;
        this.A02 = obj2;
        this.A01 = obj;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05;
        int i;
        String strA0o;
        switch (this.f2309$t) {
            case 0:
                iA05 = C0DX.A05(533654189);
                CommerceBubbleModel commerceBubbleModel = ((CommerceData) this.A02).A00;
                if (commerceBubbleModel != null) {
                    C140246hI c140246hI = (C140246hI) this.A00;
                    c140246hI.A01.A00(commerceBubbleModel.BLW(), commerceBubbleModel.getId());
                    AbstractC36436HSr.A11((Intent) this.A01, view, c140246hI.A02.A06());
                }
                i = -963889327;
                break;
            case 1:
                iA05 = C0DX.A05(-798518669);
                CommerceBubbleModel commerceBubbleModel2 = ((CommerceData) this.A02).A00;
                if (commerceBubbleModel2 != null) {
                    C140256hJ c140256hJ = (C140256hJ) this.A00;
                    c140256hJ.A01.A00(commerceBubbleModel2.BLW(), commerceBubbleModel2.getId());
                    AbstractC36436HSr.A11((Intent) this.A01, view, c140256hJ.A02.A06());
                }
                i = 835971386;
                break;
            case 2:
                iA05 = C0DX.A05(-1675151199);
                PlatformGenericAttachmentItem platformGenericAttachmentItem = (PlatformGenericAttachmentItem) this.A02;
                CallToAction callToAction = platformGenericAttachmentItem.A05;
                if (callToAction != null) {
                    AbstractC39202Ij8 abstractC39202Ij8 = (AbstractC39202Ij8) this.A00;
                    C209359xQ c209359xQA09 = AbstractC36441HSw.A09(platformGenericAttachmentItem, callToAction);
                    InterfaceC187018r0 interfaceC187018r0 = abstractC39202Ij8.A00;
                    if (interfaceC187018r0 != null) {
                        interfaceC187018r0.Ch1(abstractC39202Ij8, c209359xQA09);
                    }
                }
                i = -1079914946;
                break;
            case 3:
                iA05 = C0DX.A05(621052704);
                C7Lq c7Lq = (C7Lq) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                HT4 ht4 = (HT4) this.A02;
                CallerContext callerContext = C7Lq.A06;
                HT4 ht4A0J = C18N.A0J(ht4, C58462jc.class, 109770997, 832559223);
                if (ht4A0J != null && (strA0o = ht4A0J.A0o()) != null) {
                    Intent intentA0C = AbstractC93734aB.A0C();
                    Uri uriBuild = Uri.parse(strA0o).buildUpon().appendQueryParameter("ref", "messenger_share").build();
                    intentA0C.setData(uriBuild);
                    ((C45611zV) c7Lq.A05.get()).A0C(c7Lq.getContext(), uriBuild, EnumC32458FLa.A00.A00(uriBuild) == EnumC32458FLa.A0F ? uriBuild : null, fbUserSession, C0RG.A0E);
                }
                i = 820784299;
                break;
            default:
                iA05 = C0DX.A05(-1288032518);
                ((C40862JVo) this.A01).A00((MessageSuggestedReply) this.A02);
                i = 577900435;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
