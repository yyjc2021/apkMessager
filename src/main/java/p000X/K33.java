package p000X;

import android.view.View;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.video.player.RichVideoPlayer;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class K33 implements InterfaceC12370Yv {
    public final /* synthetic */ C40995JaQ A00;

    public K33(C40995JaQ c40995JaQ) {
        this.A00 = c40995JaQ;
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ4(int i) {
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ5(int i, float f, int i2) {
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC12370Yv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CJ6(int i) {
        C40899JXc c40899JXc;
        String str;
        C40995JaQ c40995JaQ = this.A00;
        int i2 = c40995JaQ.A01;
        if (i2 != 0) {
            c40995JaQ.A00 += i - i2;
        }
        c40995JaQ.A09.A0F = Integer.valueOf(c40995JaQ.A00);
        if (i != i2) {
            if (c40995JaQ.A02(i2) instanceof C39100IgX) {
                View viewA02 = c40995JaQ.A02(c40995JaQ.A01);
                C24750yX.A0K(viewA02, "null cannot be cast to non-null type com.facebook.messaging.media.viewer.video.VideoMessageMediaView");
                RichVideoPlayer richVideoPlayer = (RichVideoPlayer) viewA02;
                if (richVideoPlayer.isPlaying()) {
                    richVideoPlayer.Cgd(EnumC105054wK.A2i);
                }
            }
            c40995JaQ.A01 = i;
        }
        if (c40995JaQ.A0B != null) {
            View viewA022 = c40995JaQ.A02(c40995JaQ.A03.A0I());
            if (viewA022 instanceof C39242IkF) {
                C38775IYn c38775IYn = ((C39242IkF) viewA022).A0A;
                if (c38775IYn != null) {
                    C40899JXc c40899JXc2 = c40995JaQ.A0B;
                    if (c40899JXc2 != null) {
                        c40899JXc2.A01(c38775IYn);
                    }
                } else {
                    C40899JXc c40899JXc3 = c40995JaQ.A0B;
                    if (c40899JXc3 != null) {
                        C38775IYn c38775IYn2 = new C38775IYn();
                        c38775IYn2.A01 = true;
                        c38775IYn2.A00 = null;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c40899JXc3.A01(c38775IYn2);
                    }
                }
            }
            if (viewA022 instanceof C39100IgX) {
                RichVideoPlayer richVideoPlayer2 = (RichVideoPlayer) viewA022;
                richVideoPlayer2.Ahp();
                long jBND = richVideoPlayer2.BND();
                C40899JXc c40899JXc4 = c40995JaQ.A0B;
                if (c40899JXc4 != null) {
                    MediaViewFragment mediaViewFragment = c40899JXc4.A00;
                    String strName = ((FbDataConnectionManager) C273418w.A0D(mediaViewFragment.A17)).A04().name();
                    C41853JqY c41853JqY = mediaViewFragment.A0K;
                    if (c41853JqY != null) {
                        ThreadKey threadKey = mediaViewFragment.A0X;
                        if (threadKey != null) {
                            MediaMessageItem mediaMessageItem = mediaViewFragment.A0e;
                            Message messageAzZ = mediaMessageItem != null ? mediaMessageItem.AzZ() : null;
                            C24750yX.A0G(strName, 0);
                            C41853JqY.A00(messageAzZ != null ? (AbstractC182408iA.A05(messageAzZ) || C118395hd.A02(messageAzZ)) ? new BT1(AbstractC182408iA.A03(messageAzZ), AbstractC182408iA.A02(messageAzZ), 6) : null : null, c41853JqY, threadKey, Long.valueOf(jBND), strName);
                            if (viewA022 instanceof C37312HnF) {
                                C37312HnF c37312HnF = (C37312HnF) viewA022;
                                C167327sI c167327sIA00 = C37312HnF.A00(c37312HnF);
                                if (c167327sIA00 != null) {
                                    c167327sIA00.Ahp();
                                }
                                long jBND2 = C37312HnF.A00(c37312HnF) != null ? r0.BND() : -1L;
                                C40899JXc c40899JXc5 = c40995JaQ.A0B;
                                if (c40899JXc5 != null) {
                                    MediaViewFragment mediaViewFragment2 = c40899JXc5.A00;
                                    String strName2 = ((FbDataConnectionManager) C273418w.A0D(mediaViewFragment2.A17)).A04().name();
                                    C41853JqY c41853JqY2 = mediaViewFragment2.A0K;
                                    if (c41853JqY2 != null) {
                                        ThreadKey threadKey2 = mediaViewFragment2.A0X;
                                        if (threadKey2 != null) {
                                            MediaMessageItem mediaMessageItem2 = mediaViewFragment2.A0e;
                                            Message messageAzZ2 = mediaMessageItem2 != null ? mediaMessageItem2.AzZ() : null;
                                            C24750yX.A0G(strName2, 0);
                                            C41853JqY.A00(messageAzZ2 != null ? (AbstractC182408iA.A05(messageAzZ2) || C118395hd.A02(messageAzZ2)) ? new BT1(AbstractC182408iA.A03(messageAzZ2), AbstractC182408iA.A02(messageAzZ2), 6) : null : null, c41853JqY2, threadKey2, Long.valueOf(jBND2), strName2);
                                        }
                                    }
                                }
                            }
                            c40899JXc = c40995JaQ.A0B;
                            if (c40899JXc == null) {
                                c40899JXc.A00(i);
                                return;
                            }
                            return;
                        }
                        str = "threadKey";
                    }
                    str = "mediaViewerLogger";
                } else {
                    if (viewA022 instanceof C37312HnF) {
                    }
                    c40899JXc = c40995JaQ.A0B;
                    if (c40899JXc == null) {
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }
}
