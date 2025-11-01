package p000X;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.audiooutput.AudioOutputImplementation;

/* renamed from: X.AFy, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21293AFy implements InterfaceC22017AeF {

    /* renamed from: $t */
    public final int f804$t;
    public final Object A00;

    public C21293AFy(Object obj, int i) {
        this.f804$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC22017AeF
    public void AAc() {
        C8C9 c8c9AhZ;
        InterfaceC186898qn interfaceC186898qnA0l;
        String str;
        C8KB c8kb;
        if (this.f804$t == 0) {
            ((C209649yE) this.A00).A0B.invoke();
            return;
        }
        AudioOutputImplementation audioOutputImplementation = (AudioOutputImplementation) this.A00;
        C0M4 c0m4 = audioOutputImplementation.A03.A00;
        if (((C174148Bf) c0m4.get()).A01()) {
            C9U0 c9u0 = (C9U0) C273418w.A0D(audioOutputImplementation.A01);
            c8c9AhZ = c9u0 != null ? InterfaceC186898qn.A00(c9u0) : null;
        } else {
            c8c9AhZ = AbstractC165637oT.A0l(audioOutputImplementation.A02).AhZ();
        }
        if (c8c9AhZ == C8C9.A02) {
            if (Build.VERSION.SDK_INT > 30) {
                Context context = audioOutputImplementation.A00;
                Object systemService = context.getSystemService("audio");
                C24750yX.A0K(systemService, "null cannot be cast to non-null type android.media.AudioManager");
                C09U c09uA00 = C09T.A00(((AudioManager) systemService).getDevices(2));
                while (c09uA00.hasNext()) {
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) c09uA00.next();
                    if (audioDeviceInfo.getType() == 7 || audioDeviceInfo.getType() == 8) {
                        C8KB c8kb2 = ((AbstractC199529br) audioOutputImplementation).A00;
                        if (c8kb2 != null) {
                            C9Z8 c9z8 = C9Z8.A02;
                            String strA0l = AbstractC93744aC.A0l(context.getResources(), audioDeviceInfo.getProductName(), 2132018779);
                            C24750yX.A0C(strA0l);
                            c8kb2.A03(new C194939Hi(null, null, EnumC34131dQ.A17, EnumC45771zl.SIZE_32, null, null, c9z8, strA0l, null, C17700kr.A00, 0, 0, 3000L, false));
                        }
                    }
                }
                return;
            }
            if (((C174148Bf) c0m4.get()).A01()) {
                C9U0 c9u02 = (C9U0) C273418w.A0D(audioOutputImplementation.A01);
                if (c9u02 == null) {
                    return;
                } else {
                    interfaceC186898qnA0l = c9u02.A02.A00;
                }
            } else {
                interfaceC186898qnA0l = AbstractC165637oT.A0l(audioOutputImplementation.A02);
            }
            C23951BSo c23951BSoAfw = interfaceC186898qnA0l.Afw();
            if (c23951BSoAfw == null || (str = c23951BSoAfw.A02) == null || (c8kb = ((AbstractC199529br) audioOutputImplementation).A00) == null) {
                return;
            }
            C9Z8 c9z82 = C9Z8.A02;
            String strA0l2 = AbstractC93744aC.A0l(audioOutputImplementation.A00.getResources(), str, 2132018779);
            C24750yX.A0C(strA0l2);
            c8kb.A03(new C194939Hi(null, null, EnumC34131dQ.A17, EnumC45771zl.SIZE_32, null, null, c9z82, strA0l2, null, C17700kr.A00, 0, 0, 3000L, false));
        }
    }
}
