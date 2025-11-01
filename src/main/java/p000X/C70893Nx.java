package p000X;

import android.net.Uri;
import android.os.RemoteException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.presence.DefaultPresenceManager;
import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.3Nx */
/* loaded from: classes2.dex */
public final class C70893Nx implements OXZ {
    public static final Map A05 = C05A.A0D(C18N.A17("Active Now", "ACTIVENOW"), C18N.A17("Closed Connections", "CLOSECONNECTIONS"), C18N.A17("Notes", "NOTES"), C18N.A17("Stories", "MONTAGE"), C18N.A17("Memories", "MEMORIES"), C18N.A17("Unread Reels", "UNREADREELS"));
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C35931gr A04;

    @Override // p000X.OXZ
    public Map getExtraFileFromWorkerThread(File file, FbUserSession fbUserSession) throws IOException {
        ImmutableList immutableListA0d;
        boolean zA0U = C24750yX.A0U(file, fbUserSession);
        AbstractC29061Hl.A05(this.A00.A00.A00, fbUserSession, 69547);
        if (!C18O.A1W(C272118f.A01(131141), C02P.A0Q)) {
            return C05A.A0E();
        }
        C06A c06a = new C06A(2);
        File fileA0F = AnonymousClass001.A0F(file, "presence_bugreport.txt");
        PrintStream printStream = new PrintStream(new FileOutputStream(fileA0F));
        try {
            if (C18N.A1X(C1CO.A08(), 36311985687892361L)) {
                String strA0i = C18P.A0i();
                printStream.append((CharSequence) "correlationId: ").append((CharSequence) strA0i).append('\n');
                C83463u8 c83463u8 = (C83463u8) C272118f.A01(32882);
                C2L6 c2l6 = new C2L6(C38941mF.A00);
                c2l6.A0r("correlationId", strA0i);
                Integer num = C0RG.A00;
                try {
                    C81243pv c81243pvCfH = c83463u8.A01.CfH();
                    try {
                        c81243pvCfH.A03(null, num, "/presence_diagnostic", AbstractC29281Ij.A0E(c2l6.toString()));
                        c81243pvCfH.A07();
                    } catch (Throwable th) {
                        c81243pvCfH.A07();
                        throw th;
                    }
                } catch (RemoteException e) {
                    C1BN.A0B();
                    C18960nH.A0L("MqttPushServiceWrapper", "%s failed", e, "publish");
                }
            }
            printStream.append((CharSequence) "Presence manager debug info:\n");
            DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) ((C46M) C273418w.A0D(this.A01));
            C1YJ c1yj = defaultPresenceManager.A0h;
            c1yj.A01 = defaultPresenceManager.B3L().size();
            printStream.append((CharSequence) c1yj.toString()).append('\n');
            printStream.append((CharSequence) "==================\n\n");
            printStream.append((CharSequence) "Presence settings:\n");
            PrintStream printStreamAppend = printStream.append((CharSequence) "Is presence enabled: ").append((CharSequence) (((C31951Xi) C273418w.A0D(this.A02)).A07() ? "ON" : "OFF")).append((CharSequence) "\n").append((CharSequence) "Legacy setting: ");
            C31951Xi c31951Xi = (C31951Xi) C273418w.A0D(this.A02);
            C1BN.A09();
            C31951Xi.A02(c31951Xi);
            TriState triStateAcA = C31951Xi.A00(c31951Xi).AcA(C31951Xi.A01(c31951Xi).A03);
            printStreamAppend.append((CharSequence) (triStateAcA.isSet() ? triStateAcA.asBoolean() ? "ON" : "OFF" : triStateAcA.toString())).append((CharSequence) "\n");
            printStream.append((CharSequence) "==================\n\n");
            printStream.append((CharSequence) "Inbox Tray Internal settings:\n");
            Map map = A05;
            LinkedHashMap linkedHashMap = new LinkedHashMap(C03S.A00(map.size()));
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entry = (Map.Entry) itA12.next();
                linkedHashMap.put(entry.getKey(), this.A04.A01(AnonymousClass001.A0i(entry)));
            }
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            Iterator itA10 = AnonymousClass001.A10(linkedHashMap);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                if (entryA13.getValue() != null) {
                    linkedHashMapA10.put(entryA13.getKey(), entryA13.getValue());
                }
            }
            Map mapA0A = C05A.A0A(linkedHashMapA10);
            if (mapA0A.isEmpty()) {
                printStream.append((CharSequence) "No overrides set\n");
            } else {
                printStream.append((CharSequence) "Pog type overrides:\n");
                Iterator itA122 = AnonymousClass001.A12(mapA0A);
                while (itA122.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                    String strA0j = AnonymousClass001.A0j(entryA132);
                    Object value = entryA132.getValue();
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("  ");
                    sbA0k.append(strA0j);
                    sbA0k.append(": ");
                    sbA0k.append(value);
                    printStream.append((CharSequence) AnonymousClass001.A0g(sbA0k, '\n'));
                }
            }
            printStream.append((CharSequence) "==================\n\n");
            printStream.append((CharSequence) "Presence state change cache:\n");
            Iterable iterable = ((C56O) C1C7.A01(null, this.A00.A00.A00, fbUserSession, 69547)).A00;
            if (iterable == null) {
                iterable = C17700kr.A00;
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                printStream.append((CharSequence) AnonymousClass001.A0h(it)).append('\n');
            }
            printStream.append((CharSequence) "==================\n\n");
            printStream.append((CharSequence) "Presence manager user states:\n");
            Iterator<E> it2 = AbstractC1072852c.A00(Predicates.ObjectPredicate.NOT_NULL, ((DefaultPresenceManager) ((C46M) C273418w.A0D(this.A01))).A0x.values()).iterator();
            while (it2.hasNext()) {
                C51262Oq c51262Oq = (C51262Oq) it2.next();
                C24750yX.A0F(c51262Oq);
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("User { user_key: ");
                sbA0k2.append(c51262Oq.A06.f3830id);
                sbA0k2.append(" isOnline: ");
                sbA0k2.append(c51262Oq.A08);
                sbA0k2.append(" isPushable: ");
                sbA0k2.append(c51262Oq.A09);
                sbA0k2.append(" isOnMessenger: ");
                sbA0k2.append(c51262Oq.A05);
                sbA0k2.append(" lastActiveSeconds: ");
                sbA0k2.append(c51262Oq.A03);
                sbA0k2.append(" lastTimeMqttUpdatedMs: ");
                sbA0k2.append(c51262Oq.A04);
                sbA0k2.append(" activeClientBitField: ");
                sbA0k2.append(c51262Oq.A00);
                sbA0k2.append(" allCapabilities: ");
                sbA0k2.append(c51262Oq.A01);
                sbA0k2.append(" alohaProxyUserId: ");
                sbA0k2.append(c51262Oq.A02);
                sbA0k2.append(" isTypingInThreads: ");
                sbA0k2.append(c51262Oq.A07.keySet());
                printStream.append((CharSequence) AnonymousClass001.A0e(" }", sbA0k2)).append('\n');
            }
            printStream.flush();
            printStream.close();
            c06a.put("presence_bugreport.txt", C24750yX.A03(Uri.fromFile(fileA0F)));
            FbUserSession fbUserSession2 = C19p.A07;
            FbUserSession fbUserSessionA04 = C273418w.A04(this.A03);
            File fileA0F2 = AnonymousClass001.A0F(file, "presence_debug_log.txt");
            printStream = new PrintStream(new FileOutputStream(fileA0F2));
            C24750yX.A0G(fbUserSessionA04, zA0U ? 1 : 0);
            AnonymousClass214 anonymousClass214 = (AnonymousClass214) C1C7.A01(null, this.A00.A00.A00, fbUserSessionA04, 66117);
            synchronized (anonymousClass214) {
                immutableListA0d = C18N.A0d(anonymousClass214.A01);
            }
            C4GG c4ggA0e = C18N.A0e(immutableListA0d);
            while (c4ggA0e.hasNext()) {
                printStream.append((CharSequence) AnonymousClass001.A0h(c4ggA0e)).append('\n');
            }
            printStream.flush();
            printStream.close();
            c06a.put("presence_debug_log.txt", C24750yX.A03(Uri.fromFile(fileA0F2)));
            return c06a;
        } finally {
        }
    }

    @Override // p000X.OXZ
    public String getName() {
        return "Presence";
    }

    @Override // p000X.OXZ
    public boolean shouldSendAsync() {
        return false;
    }
}
