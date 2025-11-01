package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteTypeEnum;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.3q8 */
/* loaded from: classes3.dex */
public final class C81343q8 {
    public final FbUserSession A00;
    public final List A01;
    public final Set A02;
    public final ConcurrentHashMap A03;
    public final ConcurrentHashMap A04;
    public final ConcurrentHashMap A05;
    public final ConcurrentHashMap A06;

    public C81343q8(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A03 = new ConcurrentHashMap();
        this.A06 = new ConcurrentHashMap();
        this.A02 = Collections.newSetFromMap(new ConcurrentHashMap());
        this.A05 = new ConcurrentHashMap();
        this.A04 = new ConcurrentHashMap();
        this.A01 = new ArrayList();
        for (InterfaceC93654a1 interfaceC93654a1 : C81353q9.A00) {
            this.A03.put(interfaceC93654a1.getName(), interfaceC93654a1);
        }
    }

    public final P1N A00(Note note) {
        long j = note.A05;
        String str = note.A0M;
        NoteTypeEnum noteTypeEnum = note.A0C;
        String str2 = note.A0L;
        C24750yX.A0G(str, 1);
        C24750yX.A0G(noteTypeEnum, 2);
        C24750yX.A0G(str2, 3);
        AbstractC272018e.A05(68418);
        if (!C35791gc.A01(this.A00)) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.A06;
        Long lValueOf = Long.valueOf(j);
        if (concurrentHashMap.containsKey(lValueOf)) {
            return (P1N) concurrentHashMap.get(lValueOf);
        }
        Set set = this.A02;
        if (set.contains(lValueOf)) {
            return null;
        }
        P1N p1nA01 = A01(noteTypeEnum, str, str2);
        if (p1nA01 != null) {
            concurrentHashMap.put(lValueOf, p1nA01);
            return p1nA01;
        }
        set.add(lValueOf);
        return p1nA01;
    }

    public final P1N A01(NoteTypeEnum noteTypeEnum, String str, String str2) {
        P1N p1n;
        C24750yX.A0G(str, 0);
        Iterator it = this.A04.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                Iterator it2 = this.A05.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(it2);
                    String strA0j = AnonymousClass001.A0j(entryA13);
                    p1n = (P1N) entryA13.getValue();
                    if (!AbstractC18130li.A0V(str, strA0j, true)) {
                        if (AbstractC56632gB.A00(noteTypeEnum) && AbstractC18130li.A0V(str2, strA0j, true)) {
                            return p1n;
                        }
                    }
                }
                return null;
            }
            Map.Entry entryA132 = AnonymousClass001.A13(it);
            String strA0j2 = AnonymousClass001.A0j(entryA132);
            p1n = (P1N) entryA132.getValue();
            if (str.equalsIgnoreCase(strA0j2) || (AbstractC56632gB.A00(noteTypeEnum) && str2.equalsIgnoreCase(strA0j2))) {
                break;
            }
        }
        return p1n;
    }
}
