package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.darts.EventId;
import com.facebook.darts.SignalConfig;
import com.facebook.storage.cask.fbapps.FBCask;
import com.google.common.collect.ImmutableCollection;
import java.io.File;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes9.dex */
public final class N12 {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public Map A08;
    public AtomicBoolean A09;
    public boolean A0A;

    public static final LinkedHashMap A00(N12 n12) {
        Set setEntrySet = n12.A08.entrySet();
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(setEntrySet));
        Iterator it = setEntrySet.iterator();
        if (!it.hasNext()) {
            return linkedHashMapA0s;
        }
        Map.Entry entryA13 = AnonymousClass001.A13(it);
        entryA13.getKey();
        entryA13.getValue();
        throw AnonymousClass001.A0R("timestamps");
    }

    public final synchronized void A01() {
        System.nanoTime();
        ((InterfaceC17960lN) C273418w.A0D(this.A03)).now();
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        System.nanoTime();
        C4GG c4ggA0e = C18N.A0e((ImmutableCollection) ((NFW) C273418w.A0D(this.A04)).A01().values());
        while (c4ggA0e.hasNext()) {
            SignalConfig signalConfig = (SignalConfig) c4ggA0e.next();
            long j = signalConfig.A03;
            if (j > 0) {
                EventId eventId = signalConfig.A04;
                Long l = (Long) linkedHashMapA10.get(eventId);
                linkedHashMapA10.put(eventId, Long.valueOf(Math.max(l != null ? l.longValue() : 0L, j)));
            }
        }
        System.nanoTime();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            EventId eventId2 = (EventId) entryA13.getKey();
            ((Number) entryA13.getValue()).longValue();
            this.A08.get(eventId2);
        }
        Map map = this.A08;
        if (!map.isEmpty()) {
            try {
                FBCask fBCask = (FBCask) C273418w.A0D(this.A02);
                M1Y m1y = AbstractC47492Mj1.A00;
                C24750yX.A0D(m1y);
                File fileA0F = AnonymousClass001.A0F(fBCask.A04(this.A00, m1y), "DARTS_EVENTS");
                AbstractC44812L6r.A1T(fileA0F);
                fileA0F.createNewFile();
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(AbstractC44810L6p.A0b(fileA0F));
                try {
                    objectOutputStream.writeObject(map);
                    objectOutputStream.close();
                    A00(this);
                } finally {
                }
            } catch (IOException unused) {
            }
            System.nanoTime();
        }
    }
}
