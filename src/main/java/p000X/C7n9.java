package p000X;

import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.p116ui.emoji.model.Emoji;

/* renamed from: X.7n9 */
/* loaded from: classes4.dex */
public interface C7n9 {
    void AVd();

    void BsO(CallToActionContextParams callToActionContextParams, CallToAction callToAction);

    void Bwr();

    void C8W();

    void C8X();

    boolean CAn(View view, int i, KeyEvent keyEvent);

    void CB0(int i);

    void CB1();

    void CB7();

    void CBg(View view);

    void CBi(View view, MotionEvent motionEvent);

    void CEe(boolean z);

    void CFl(ThreadKey threadKey);

    void CIx();

    void CTS(C5QV c5qv, Message message);

    void CVw(Emoji emoji);

    void Cfr(C6HV c6hv, MontageComposerFragmentParams.Builder builder);

    void DGV();
}
