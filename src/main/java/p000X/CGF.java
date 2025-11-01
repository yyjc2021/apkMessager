package p000X;

import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.msys.thread.aibot.threadsurfing.contextmenu.AiBotThreadSurfingContextMenuFragment;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.List;

/* loaded from: classes6.dex */
public final class CGF extends AbstractC1930899b {
    public boolean A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C27285Cry A03;
    public final /* synthetic */ InterfaceC164647mX A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ List A07;

    public CGF(FbUserSession fbUserSession, C27285Cry c27285Cry, InterfaceC164647mX interfaceC164647mX, String str, String str2, List list, int i) {
        this.A02 = fbUserSession;
        this.A06 = str;
        this.A01 = i;
        this.A05 = str2;
        this.A04 = interfaceC164647mX;
        this.A03 = c27285Cry;
        this.A07 = list;
    }

    @Override // p000X.AbstractC1930899b
    public void A00(View view, MotionEvent motionEvent) {
        Integer num;
        Boolean bool;
        String str;
        int i;
        if (motionEvent.getAction() == 1) {
            C27285Cry c27285Cry = this.A03;
            String str2 = this.A06;
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            List list = this.A07;
            int i2 = this.A01;
            String str3 = this.A05;
            InterfaceC164647mX interfaceC164647mX = this.A04;
            C24750yX.A0G(str2, 0);
            if (list.isEmpty()) {
                return;
            }
            FbUserSession fbUserSessionA02 = C1BN.A02();
            C4A5 c4a5A03 = C1CO.A03();
            C1DO c1do = C1DO.A0A;
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
            int iAxU = (int) (mobileConfigUnsafeContext.AcD(c1do, 72341358232607582L) ? mobileConfigUnsafeContext.AxU(c1do, 72622833209115822L) : mobileConfigUnsafeContext.AxI(72622833209115822L));
            Integer[] numArrA1b = AbstractC22354AkF.A1b();
            int length = numArrA1b.length;
            int i3 = 0;
            while (true) {
                if (i3 < length) {
                    num = numArrA1b[i3];
                    switch (num.intValue()) {
                        case 1:
                            i = 2;
                            break;
                        case 2:
                            i = 0;
                            break;
                        default:
                            i = 1;
                            break;
                    }
                    if (i != iAxU) {
                        i3++;
                    }
                } else {
                    num = C0RG.A0C;
                }
            }
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                bool = false;
                C4H5 c4h5 = c27285Cry.A01;
                C113905Vz c113905Vz = new C113905Vz();
                c113905Vz.A02 = (CharSequence) ((C03R) list.get(0)).first;
                AbstractC22356AkH.A1Q(C28484Dba.A00, c113905Vz, C0RG.A0Y, (String) ((C03R) list.get(0)).second);
                c4h5.ARf(AbstractC1519979g.A00(c113905Vz, AbstractC147366u7.A00(C0RG.A0B), null));
                str = null;
            } else if (iIntValue != 1) {
                str = null;
                bool = null;
            } else {
                bool = true;
                C0X0 c0x0BjJ = c27285Cry.A02.BjJ();
                if (c0x0BjJ != null) {
                    String strA05 = C6EI.A05(interfaceC164647mX);
                    AiBotThreadSurfingContextMenuFragment aiBotThreadSurfingContextMenuFragment = new AiBotThreadSurfingContextMenuFragment();
                    aiBotThreadSurfingContextMenuFragment.setArguments(AbstractC071909t.A00(C18N.A17("AiBotThreadSurfingContextMenuFragment.arg_prompts", list), C18N.A17("AiBotThreadSurfingContextMenuFragment.arg_thread_id", str2), C18O.A0y("AiBotThreadSurfingContextMenuFragment.arg_entity_index", i2), C18N.A17("AiBotThreadSurfingContextMenuFragment.arg_entity_name", str3), C18N.A17("AiBotThreadSurfingContextMenuFragment.arg_bot_response_id", strA05)));
                    aiBotThreadSurfingContextMenuFragment.A1V(c0x0BjJ, Integer.valueOf(C09670Ly.A01(rawX)), "AiBotThreadSurfingContextMenuFragment_tag", C09670Ly.A01(rawY));
                }
                str = "entity";
            }
            C2J8 c2j8A0d = AbstractC22357AkI.A0d(c27285Cry.A00);
            Integer numValueOf = Integer.valueOf(i2);
            C24750yX.A0G(fbUserSessionA02, 0);
            C2J8.A04(null, null, EnumC77263iL.A01, null, C2J8.A01(bool, numValueOf, str3, null), c2j8A0d, null, str, null, null, str2, C6EI.A05(interfaceC164647mX), null, null, 0, 8, Integer.MIN_VALUE);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        if (this.A00) {
            return;
        }
        String str = this.A06;
        int i = this.A01;
        String str2 = this.A05;
        InterfaceC164647mX interfaceC164647mX = this.A04;
        C2J8 c2j8A10 = AbstractC165627oS.A10();
        C2J8.A04(null, null, EnumC77263iL.A01, null, C2J8.A01(null, Integer.valueOf(i), str2, null), c2j8A10, null, null, null, null, str, C6EI.A05(interfaceC164647mX), null, null, 1, 8, Integer.MIN_VALUE);
        this.A00 = true;
    }
}
