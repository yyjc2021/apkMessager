package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.effect.EffectImplementation;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationApi;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationSharedEffectInfo;
import com.facebook.user.model.User;

/* loaded from: classes5.dex */
public final class ASS implements Runnable {
    public static final String __redex_internal_original_name = "VideoEffectCommunicationProxyImpl$onReceiveGroupEffect$1";
    public final /* synthetic */ C176778Nr A00;
    public final /* synthetic */ VideoEffectCommunicationSharedEffectInfo A01;

    public ASS(C176778Nr c176778Nr, VideoEffectCommunicationSharedEffectInfo videoEffectCommunicationSharedEffectInfo) {
        this.A00 = c176778Nr;
        this.A01 = videoEffectCommunicationSharedEffectInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        int i;
        Object[] objArr;
        String str;
        C175468Ha c175468Ha = (C175468Ha) AbstractC29061Hl.A06(this.A00.A01, 66472);
        VideoEffectCommunicationSharedEffectInfo videoEffectCommunicationSharedEffectInfo = this.A01;
        String str2 = videoEffectCommunicationSharedEffectInfo.initiatorId;
        long j = videoEffectCommunicationSharedEffectInfo.effectId;
        String str3 = videoEffectCommunicationSharedEffectInfo.effectName;
        String str4 = videoEffectCommunicationSharedEffectInfo.effectThumbnailUri;
        Uri uriA04 = null;
        if (str4 != null) {
            try {
                uriA04 = C0C4.A04(str4);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        String str5 = videoEffectCommunicationSharedEffectInfo.cryptoHash;
        for (C9a7 c9a7 : c175468Ha.A0K) {
            if (c9a7 instanceof C1919192j) {
                EffectImplementation effectImplementation = ((C1919192j) c9a7).A00;
                User userA00 = EffectImplementation.A00(effectImplementation, str2);
                if (((C41753Jmy) C273418w.A0D(effectImplementation.A0B)).A03(AbstractC165627oS.A0O(effectImplementation.A09).A04(String.valueOf(j)))) {
                    EffectImplementation.A01(effectImplementation, userA00);
                } else {
                    String str6 = str3 == null ? "" : str3;
                    C8KB c8kb = ((AbstractC199529br) effectImplementation).A00;
                    if (c8kb != null) {
                        C9Z8 c9z8 = C9Z8.A0r;
                        if (userA00 == null || (str = userA00.A0a.firstName) == null || str.length() == 0) {
                            context = effectImplementation.A01;
                            i = 2132032119;
                            objArr = new Object[]{str6};
                        } else {
                            context = effectImplementation.A01;
                            i = 2132032120;
                            objArr = new Object[]{str, str6};
                        }
                        String string = context.getString(i, objArr);
                        C24750yX.A0F(string);
                        c8kb.A03(new C194939Hi(uriA04, null, null, EnumC45771zl.SIZE_32, null, null, c9z8, string, null, C17700kr.A00, 0, 0, 3000L, true));
                    }
                    if (str5 == null || str5.length() == 0) {
                        ((C175468Ha) C273418w.A0D(effectImplementation.A0C)).A03(j, str2, C0RG.A1G, str5);
                    } else {
                        C8KB c8kb2 = ((AbstractC199529br) effectImplementation).A00;
                        if (c8kb2 != null) {
                            C176198Kj c176198Kj = c8kb2.A00;
                            if (!C8r3.A0S(c176198Kj)) {
                                throw C18N.A0k();
                            }
                            Context context2 = ((InterfaceC22323Ajk) C8r3.A0N(c176198Kj)).getContext();
                            if (context2 != null) {
                                ((C201139gT) C273418w.A0D(effectImplementation.A0G)).A00(context2, new RunnableC21637AUj(effectImplementation, str2, str5, j));
                            }
                        } else {
                            continue;
                        }
                    }
                }
            } else if (c9a7 instanceof C8HZ) {
                C8HY c8hy = ((C8HZ) c9a7).A00;
                if (((C41753Jmy) C273418w.A0D(c8hy.A05)).A03(((C8HU) AbstractC29061Hl.A06(c8hy.A00, 66018)).A04(String.valueOf(j)))) {
                    C273418w.A0G(c8hy.A08);
                    VideoEffectCommunicationApi videoEffectCommunicationApiA00 = C209919ym.A00();
                    if (videoEffectCommunicationApiA00 != null) {
                        videoEffectCommunicationApiA00.setGroupEffectStatus(Long.valueOf(j), 4);
                    }
                }
            }
        }
    }
}
