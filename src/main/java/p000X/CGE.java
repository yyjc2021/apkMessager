package p000X;

import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.aibot.reminders.contextmenu.AiBotRemindersContextMenuFragment;
import com.facebook.xapp.messaging.contextualmessage.model.ContextualMessageEntity;

/* loaded from: classes6.dex */
public final class CGE extends AbstractC1930899b {
    public final C273418w A00 = C273518x.A00(69309);
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ C27284Crx A02;
    public final /* synthetic */ ContextualMessageEntity A03;
    public final /* synthetic */ InterfaceC164647mX A04;
    public final /* synthetic */ String A05;

    public CGE(ThreadKey threadKey, C27284Crx c27284Crx, ContextualMessageEntity contextualMessageEntity, InterfaceC164647mX interfaceC164647mX, String str) {
        this.A02 = c27284Crx;
        this.A05 = str;
        this.A04 = interfaceC164647mX;
        this.A03 = contextualMessageEntity;
        this.A01 = threadKey;
    }

    @Override // p000X.AbstractC1930899b
    public void A00(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            C27284Crx c27284Crx = this.A02;
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            String str = this.A05;
            String str2 = ((AbstractC187088rA) this.A04).A08;
            ContextualMessageEntity contextualMessageEntity = this.A03;
            C24750yX.A0G(str2, 3);
            C0X0 c0x0BjJ = c27284Crx.A02.BjJ();
            if (c0x0BjJ != null) {
                ThreadKey threadKey = c27284Crx.A00;
                AiBotRemindersContextMenuFragment aiBotRemindersContextMenuFragment = new AiBotRemindersContextMenuFragment();
                aiBotRemindersContextMenuFragment.setArguments(AbstractC22361AkM.A05("AiBotRemindersContextMenuFragment.arg_contextual_message_entity", contextualMessageEntity, C18N.A17("AiBotRemindersContextMenuFragment.arg_thread_key", threadKey), C18N.A17("AiBotRemindersContextMenuFragment.arg_message_text", str), C18N.A17("AiBotRemindersContextMenuFragment.arg_message_id", str2)));
                C143536nK c143536nK = c27284Crx.A01;
                if (c143536nK != null) {
                    aiBotRemindersContextMenuFragment.A1K(new C5EZ(c143536nK));
                }
                aiBotRemindersContextMenuFragment.A02 = new C26948CmC(c27284Crx);
                aiBotRemindersContextMenuFragment.A1V(c0x0BjJ, Integer.valueOf(C09670Ly.A01(rawX)), "MsysAiBotRemindersSpanClickHandler", C09670Ly.A01(rawY));
            }
            C27834D8r c27834D8r = (C27834D8r) C273418w.A0D(this.A00);
            C27834D8r.A01(EnumC26019CNt.MESSAGE, this.A01, c27834D8r, null, null);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        ((C27834D8r) C273418w.A0D(this.A00)).A02(null, EnumC26019CNt.MESSAGE, this.A01, null, null, ((AbstractC187088rA) this.A04).A08);
    }
}
