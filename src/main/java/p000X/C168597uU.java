package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashMap;
import java.util.UUID;

/* renamed from: X.7uU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168597uU implements InterfaceC30531Og {
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final ThreadKey A07;
    public final C6SQ A08;
    public final C2JA A09;
    public final Context A0A;
    public final EnumC28021Bz A0B;

    public C168597uU(Context context, FbUserSession fbUserSession, ThreadKey threadKey, EnumC28021Bz enumC28021Bz) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        C24750yX.A0G(threadKey, 3);
        this.A03 = fbUserSession;
        this.A0A = context;
        this.A07 = threadKey;
        this.A0B = enumC28021Bz;
        this.A04 = C273518x.A00(67762);
        this.A06 = C273318u.A00(69315);
        this.A05 = C273518x.A00(69238);
        this.A08 = (C6SQ) C272118f.A01(68533);
        C2JA c2ja = (C2JA) C272118f.A01(68515);
        c2ja.A00 = AbstractC066106z.A00();
        this.A09 = c2ja;
    }

    @NeverInline
    private final String A00() {
        EnumC28021Bz enumC28021Bz;
        String string;
        if (AbstractC31971Xk.A00(this.A0A)) {
            enumC28021Bz = EnumC28021Bz.A0Y;
        } else {
            EnumC28021Bz enumC28021Bz2 = this.A0B;
            if (enumC28021Bz2 != null && (string = enumC28021Bz2.toString()) != null) {
                return string;
            }
            enumC28021Bz = EnumC28021Bz.A1r;
        }
        return enumC28021Bz.toString();
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        switch (str.hashCode()) {
            case -2047405704:
                if (str.equals(AbstractC93724aA.A00(1047))) {
                    this.A01 = true;
                    return;
                }
                break;
            case -812952152:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible")) {
                    C34781ei c34781ei = (C34781ei) this.A04.A00.get();
                    ThreadKey threadKey = this.A07;
                    if (c34781ei.A1T(String.valueOf(threadKey.A0x()))) {
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        linkedHashMapA10.put("has_bot_started_responding", String.valueOf(this.A02));
                        linkedHashMapA10.put("has_response_before_exit", String.valueOf(this.A01));
                        linkedHashMapA10.put(C18M.A00(205), String.valueOf(this.A00));
                        C2JA c2ja = this.A09;
                        linkedHashMapA10.put("thread_instance_id", c2ja.A00.toString());
                        C273418w.A0G(this.A06);
                        String strA00 = A00();
                        UUID uuid = c2ja.A01;
                        C24750yX.A0J(strA00, uuid);
                        C56332fO c56332fOA04 = C56332fO.A04(AbstractC93754aD.A0K());
                        if (threadKey.A13() && C0JZ.A00(c56332fOA04)) {
                            AbstractC165637oT.A17(c56332fOA04, threadKey, "meta_ai_thread_close");
                            c56332fOA04.A0C(TraceFieldType.TransportType, "ACT");
                            c56332fOA04.A0E(false);
                            AbstractC165637oT.A16(c56332fOA04, threadKey, strA00);
                            c56332fOA04.A0C("thread_session_id", uuid.toString());
                            c56332fOA04.A0F(linkedHashMapA10);
                            c56332fOA04.Beo();
                        }
                        C209139ws c209139ws = (C209139ws) C273418w.A0D(this.A05);
                        C273418w.A0C(c209139ws.A05).markerEnd(814289057, c209139ws.A00, (short) 4);
                        return;
                    }
                    return;
                }
                break;
            case 625107239:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnStop")) {
                    this.A00 = true;
                    return;
                }
                break;
            case 1942735149:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
                    C2JA c2ja2 = this.A09;
                    c2ja2.A00();
                    C34781ei c34781ei2 = (C34781ei) this.A04.A00.get();
                    ThreadKey threadKey2 = this.A07;
                    if (c34781ei2.A1T(String.valueOf(threadKey2.A0x()))) {
                        this.A01 = false;
                        this.A02 = false;
                        LinkedHashMap linkedHashMapA102 = C18N.A10();
                        linkedHashMapA102.put("thread_instance_id", c2ja2.A00.toString());
                        C273418w.A0G(this.A06);
                        String strA002 = A00();
                        UUID uuid2 = c2ja2.A01;
                        C24750yX.A0J(strA002, uuid2);
                        C56332fO c56332fOA042 = C56332fO.A04(AbstractC93754aD.A0K());
                        if (threadKey2.A13() && C0JZ.A00(c56332fOA042)) {
                            AbstractC165637oT.A17(c56332fOA042, threadKey2, "meta_ai_thread_open");
                            c56332fOA042.A0C(TraceFieldType.TransportType, "ACT");
                            c56332fOA042.A0E(false);
                            AbstractC165637oT.A16(c56332fOA042, threadKey2, strA002);
                            c56332fOA042.A0C("thread_session_id", uuid2.toString());
                            c56332fOA042.A0F(linkedHashMapA102);
                            c56332fOA042.Beo();
                        }
                        ((C209139ws) C273418w.A0D(this.A05)).A00(A00(), AbstractC93744aC.A0n(threadKey2));
                        return;
                    }
                    return;
                }
                break;
            case 1956440992:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                    this.A09.A02 = true;
                    this.A08.A00 = AbstractC066106z.A00();
                    return;
                }
                break;
            case 2122248825:
                if (str.equals(AbstractC93724aA.A00(1048))) {
                    this.A02 = true;
                    return;
                }
                break;
        }
        throw C18P.A0c(str);
    }
}
