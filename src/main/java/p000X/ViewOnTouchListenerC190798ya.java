package p000X;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.reactions.FastMessageReactionsPanelView;
import com.facebook.messaging.reactions.MessageReactionsOverlayFragment;
import com.facebook.messaging.rtc.incall.impl.multiparticipant.MultiParticipantView;
import com.facebook.rtc.views.omnigrid.OmniGridLayoutManager;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.8ya */
/* loaded from: classes5.dex */
public final class ViewOnTouchListenerC190798ya implements View.OnTouchListener {

    /* renamed from: $t */
    public final int f587$t;
    public final Object A00;
    public final Object A01;

    public ViewOnTouchListenerC190798ya(Object obj, Object obj2, int i) {
        this.f587$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:217:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        float rawX;
        float rawY;
        C205899pk c205899pk;
        C27503CwI c27503CwI;
        switch (this.f587$t) {
            case 0:
                C180198de c180198de = ((C180058dK) this.A01).A04;
                if (c180198de == null) {
                    return false;
                }
                boolean zA0V = C24750yX.A0V(view, motionEvent);
                if (c180198de.A00.A00(view, motionEvent)) {
                    return zA0V;
                }
                return false;
            case 1:
                FastMessageReactionsPanelView fastMessageReactionsPanelView = (FastMessageReactionsPanelView) this.A00;
                if (fastMessageReactionsPanelView.A0i) {
                    int action = motionEvent.getAction();
                    FbUserSession fbUserSession = (FbUserSession) this.A01;
                    if (motionEvent.getAction() == 3) {
                        fastMessageReactionsPanelView.A0S = null;
                    } else {
                        C9Uo c9Uo = fastMessageReactionsPanelView.A0S;
                        fastMessageReactionsPanelView.A0S = null;
                        if (fastMessageReactionsPanelView.A0d) {
                            AnonymousClass066.A00(fastMessageReactionsPanelView.A0j);
                            ((D4T) fastMessageReactionsPanelView.A0l.get()).A00(motionEvent, view, fastMessageReactionsPanelView.A0j);
                            float[] fArr = fastMessageReactionsPanelView.A0j;
                            rawX = fArr[0];
                            rawY = fArr[1];
                        } else {
                            rawX = motionEvent.getRawX();
                            rawY = motionEvent.getRawY();
                        }
                        boolean zA00 = AbstractC49292Ff.A00(fastMessageReactionsPanelView.getContext());
                        int[] iArr = new int[2];
                        fastMessageReactionsPanelView.getLocationOnScreen(iArr);
                        int i = iArr[1];
                        int i2 = fastMessageReactionsPanelView.A07 + i + fastMessageReactionsPanelView.A09;
                        float f = i;
                        int i3 = -1;
                        if (rawY >= f && rawY <= i2 + fastMessageReactionsPanelView.A0B) {
                            boolean z = false;
                            int i4 = fastMessageReactionsPanelView.A0D.getBounds().left + iArr[0] + fastMessageReactionsPanelView.A08;
                            int i5 = fastMessageReactionsPanelView.A0A;
                            int length = (((int) rawX) - (i4 - (i5 / 2))) / (fastMessageReactionsPanelView.A06 + i5);
                            if (zA00) {
                                length = fastMessageReactionsPanelView.A0k.length - length;
                            }
                            if (FastMessageReactionsPanelView.A03(fbUserSession, fastMessageReactionsPanelView) && length == fastMessageReactionsPanelView.A0k.length) {
                                z = true;
                            }
                            fastMessageReactionsPanelView.A0f = z;
                            C9Uo[] c9UoArr = fastMessageReactionsPanelView.A0k;
                            if (length <= c9UoArr.length - 1 && length >= 0) {
                                i3 = length;
                                fastMessageReactionsPanelView.A0S = c9UoArr[length];
                            }
                        }
                        if (!FastMessageReactionsPanelView.A03(fbUserSession, fastMessageReactionsPanelView)) {
                            if (i3 >= 0) {
                                if (motionEvent.getAction() == 1) {
                                }
                            }
                            int length2 = fastMessageReactionsPanelView.A0k.length;
                            if (c9Uo != fastMessageReactionsPanelView.A0S) {
                            }
                            if (action == 0) {
                            }
                        } else if (i3 != -1) {
                            fastMessageReactionsPanelView.A0e = true;
                            if (motionEvent.getAction() == 1) {
                                C9Uo c9Uo2 = fastMessageReactionsPanelView.A0S;
                                if (c9Uo2 == null || c9Uo2.A0B.A09.A00 > 1.0d) {
                                    fastMessageReactionsPanelView.A0g = true;
                                    if (c9Uo2 != null && (c205899pk = fastMessageReactionsPanelView.A0Q) != null) {
                                        String str = c9Uo2.A0D;
                                        AC9 ac9 = c205899pk.A00.A09;
                                        if (ac9 != null) {
                                            MessageReactionsOverlayFragment messageReactionsOverlayFragment = (MessageReactionsOverlayFragment) ac9.A00;
                                            Capabilities capabilities = MessageReactionsOverlayFragment.A0e;
                                            Integer num = null;
                                            String str2 = str;
                                            if (messageReactionsOverlayFragment.A0A.A01(str)) {
                                                str2 = null;
                                            }
                                            if (messageReactionsOverlayFragment.A06 == null || messageReactionsOverlayFragment.A01 == null) {
                                                str = str2;
                                                messageReactionsOverlayFragment.Ckd(num, str, messageReactionsOverlayFragment.A04 != null ? "awareness_plus" : "long_tap", null);
                                            } else {
                                                messageReactionsOverlayFragment.A0X.get();
                                                Message message = messageReactionsOverlayFragment.A05;
                                                AnonymousClass066.A00(message);
                                                ThreadKey threadKey = message.A0V;
                                                Capabilities capabilities2 = MessageReactionsOverlayFragment.A0e;
                                                ThreadSummary threadSummary = messageReactionsOverlayFragment.A06;
                                                if (C113245Sz.A00(threadSummary.A0U, threadKey, capabilities2, Boolean.valueOf(threadSummary.A2W))) {
                                                    num = messageReactionsOverlayFragment.A0A.A01(str) ? C0RG.A0C : C0RG.A00;
                                                }
                                                messageReactionsOverlayFragment.Ckd(num, str, messageReactionsOverlayFragment.A04 != null ? "awareness_plus" : "long_tap", null);
                                            }
                                        }
                                    }
                                    FastMessageReactionsPanelView.A01(fastMessageReactionsPanelView);
                                } else {
                                    fastMessageReactionsPanelView.A0S = null;
                                }
                            }
                            int length22 = fastMessageReactionsPanelView.A0k.length;
                            if (c9Uo != fastMessageReactionsPanelView.A0S) {
                                FastMessageReactionsPanelView.A01(fastMessageReactionsPanelView);
                                fastMessageReactionsPanelView.invalidate();
                                fastMessageReactionsPanelView.performHapticFeedback(3);
                                if (i3 >= 0 && i3 < length22) {
                                    C184108lM c184108lM = fastMessageReactionsPanelView.A0W;
                                    AnonymousClass066.A00(c184108lM);
                                    String str3 = fastMessageReactionsPanelView.A0k[i3].A0D;
                                    C24750yX.A0G(str3, 0);
                                    if (AbstractC165627oS.A0y(c184108lM.A01).BcV(str3)) {
                                        AbstractC49542Gf.A07(fastMessageReactionsPanelView, str3);
                                    }
                                }
                            }
                            if (action == 0) {
                                return true;
                            }
                            fastMessageReactionsPanelView.A0e = false;
                        } else {
                            if (fastMessageReactionsPanelView.A0f && !fastMessageReactionsPanelView.A0e) {
                                if (motionEvent.getAction() == 1 && (c27503CwI = fastMessageReactionsPanelView.A0P) != null) {
                                    c27503CwI.A00(fastMessageReactionsPanelView.A0U);
                                }
                            }
                            int length222 = fastMessageReactionsPanelView.A0k.length;
                            if (c9Uo != fastMessageReactionsPanelView.A0S) {
                            }
                            if (action == 0) {
                            }
                        }
                    }
                    FastMessageReactionsPanelView.A01(fastMessageReactionsPanelView);
                    fastMessageReactionsPanelView.invalidate();
                    if (action == 0) {
                    }
                }
                return false;
            case 2:
                OmniGridLayoutManager omniGridLayoutManager = ((C189628wW) this.A00).A0H;
                if (omniGridLayoutManager.A1n() || omniGridLayoutManager.A1o() || motionEvent == null) {
                    return false;
                }
                return ((C190598yG) C273418w.A0D(((MultiParticipantView) this.A01).A0A)).A06(motionEvent);
            default:
                return ((C0RD) this.A01).A00.onTouchEvent(motionEvent);
        }
    }
}
