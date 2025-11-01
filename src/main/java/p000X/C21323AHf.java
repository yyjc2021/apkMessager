package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.msys.thread.debug.MessageDebugMenuFragment;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.AHf, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21323AHf implements InterfaceC22127AgD {
    public InterfaceC90084Ig A00;

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        String string;
        String str;
        C24750yX.A0G(interfaceC21908AcS, 2);
        C0X0 c0x0BjJ = this.A00.BjJ();
        if (c0x0BjJ != null) {
            InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
            C24750yX.A0G(interfaceC164647mX, 0);
            Bundle bundleA0G = C18N.A0G();
            AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
            bundleA0G.putString("message_pk", abstractC187088rA.A08);
            Bundle bundleA0G2 = C18N.A0G();
            if (interfaceC164647mX instanceof C5WZ) {
                ImmutableList immutableList = ((C5WZ) interfaceC164647mX).A01;
                bundleA0G2.putString("photo.size", String.valueOf(immutableList.size()));
                Iterator<E> it = immutableList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    bundleA0G2.putString(AbstractC10760Rg.A0R("photo[", ']', i), next.toString());
                    i = i2;
                }
                bundleA0G2.putString("offlineThreadingId", abstractC187088rA.A0A);
                bundleA0G2.putString("sendState", abstractC187088rA.A04.toString());
                bundleA0G2.putString("messageAuthor", abstractC187088rA.A05.A07);
                bundleA0G.putBundle("data_model_bundle", bundleA0G2);
                MessageDebugMenuFragment messageDebugMenuFragment = new MessageDebugMenuFragment();
                messageDebugMenuFragment.setArguments(bundleA0G);
                messageDebugMenuFragment.A0x(c0x0BjJ, "MessageDebugActionDrawerListener");
            }
            if (interfaceC164647mX instanceof C113945We) {
                string = ((C113945We) interfaceC164647mX).A00.toString();
                str = "video.attachment";
            } else if (interfaceC164647mX instanceof C113955Wf) {
                C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
                bundleA0G2.putString("xma.title", c113955Wf.A0E);
                bundleA0G2.putString("xma.subtitle", c113955Wf.A0D);
                List list = c113955Wf.A0G;
                bundleA0G2.putString("xma.ctas.size", String.valueOf(list.size()));
                int i3 = 0;
                for (Object obj : list) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    bundleA0G2.putString(AbstractC10760Rg.A0R("xma.ctas[", ']', i3), obj.toString());
                    i3 = i4;
                }
                string = c113955Wf.A04.toString();
                str = "xma.defaultCta";
            } else {
                if (!(interfaceC164647mX instanceof C113935Wc)) {
                    if (interfaceC164647mX instanceof C6EA) {
                        string = ((C6EA) interfaceC164647mX).A00.toString();
                        str = "asset-sticker.photo";
                    }
                    bundleA0G2.putString("offlineThreadingId", abstractC187088rA.A0A);
                    bundleA0G2.putString("sendState", abstractC187088rA.A04.toString());
                    bundleA0G2.putString("messageAuthor", abstractC187088rA.A05.A07);
                    bundleA0G.putBundle("data_model_bundle", bundleA0G2);
                    MessageDebugMenuFragment messageDebugMenuFragment2 = new MessageDebugMenuFragment();
                    messageDebugMenuFragment2.setArguments(bundleA0G);
                    messageDebugMenuFragment2.A0x(c0x0BjJ, "MessageDebugActionDrawerListener");
                }
                C113935Wc c113935Wc = (C113935Wc) interfaceC164647mX;
                bundleA0G2.putString("sticker.stickerId", c113935Wc.A03);
                string = AbstractC93754aD.A0s(c113935Wc.A00);
                str = "sticker.localSticker";
            }
            bundleA0G2.putString(str, string);
            bundleA0G2.putString("offlineThreadingId", abstractC187088rA.A0A);
            bundleA0G2.putString("sendState", abstractC187088rA.A04.toString());
            bundleA0G2.putString("messageAuthor", abstractC187088rA.A05.A07);
            bundleA0G.putBundle("data_model_bundle", bundleA0G2);
            MessageDebugMenuFragment messageDebugMenuFragment22 = new MessageDebugMenuFragment();
            messageDebugMenuFragment22.setArguments(bundleA0G);
            messageDebugMenuFragment22.A0x(c0x0BjJ, "MessageDebugActionDrawerListener");
        }
    }

    @Override // p000X.InterfaceC22127AgD
    public /* synthetic */ void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }
}
