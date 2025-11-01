package p000X;

import java.util.Iterator;

/* renamed from: X.7Te, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC155927Te {
    public static final void A00(InterfaceC50857OfT interfaceC50857OfT) {
        C09H c09hA1O = AbstractC16950jO.A1O();
        InterfaceC44831L7o interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (interfaceC44831L7oCiQ.DD4()) {
            try {
                c09hA1O.add(interfaceC44831L7oCiQ.BIV(0));
            } finally {
            }
        }
        interfaceC44831L7oCiQ.close();
        Iterator<E> it = AbstractC16950jO.A1P(c09hA1O).iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (AbstractC18140lj.A0d(strA0h, "room_fts_content_sync_", false)) {
                AbstractC103134ru.A00(interfaceC50857OfT, AbstractC10760Rg.A0Z("DROP TRIGGER IF EXISTS ", strA0h));
            }
        }
    }
}
