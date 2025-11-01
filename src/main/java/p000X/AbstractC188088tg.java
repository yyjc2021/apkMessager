package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import java.util.Iterator;

/* renamed from: X.8tg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC188088tg {
    public final FbUserSession A00;

    public AbstractC188088tg(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    public C1282862g A00(Context context, Integer num, Object obj) {
        C1282862g c1282862gA00;
        if (!(this instanceof C1729285q)) {
            C1729185p c1729185p = (C1729185p) this;
            C18P.A1I(obj, num);
            if ((obj instanceof Photo) && ((Photo) obj).A0K) {
                return null;
            }
            Iterator it = c1729185p.A00.iterator();
            while (it.hasNext()) {
                c1282862gA00 = ((AbstractC188088tg) AbstractC165607oQ.A14(it.next())).A00(context, num, obj);
                if (c1282862gA00 != null) {
                }
            }
            return null;
        }
        C1729285q c1729285q = (C1729285q) this;
        int iA04 = AbstractC93754aD.A04(obj, num, 1);
        int iAuJ = obj instanceof MediaMessageItem ? ((MediaMessageItem) obj).AuJ() : obj instanceof Photo ? ((Photo) obj).A00 : 0;
        boolean z = false;
        boolean z2 = true;
        if (iAuJ != iA04) {
            z2 = false;
            if (iAuJ == 1) {
                z = true;
            }
        }
        c1282862gA00 = null;
        if (z2 || z) {
            C273418w.A0G(c1729285q.A00);
            if (C149516xq.A00(((AbstractC188088tg) c1729285q).A00)) {
                if (z2) {
                    String string = context.getString(2132029352);
                    String string2 = context.getString(2132025449);
                    Integer num2 = C0RG.A0C;
                    if (num != num2) {
                        string = null;
                    }
                    if (num != num2) {
                        string2 = null;
                    }
                    return new C1282862g(null, null, num != C0RG.A01 ? EnumC34131dQ.A31 : null, null, string, string2, null, false);
                }
                if (z) {
                    return new C1282862g(null, null, null, null, null, null, null, AbstractC93744aC.A1X(num, C0RG.A01));
                }
            }
        }
        return c1282862gA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1282862g A01(Context context, Object obj, boolean z) {
        if (!(this instanceof C1729285q)) {
            C1729185p c1729185p = (C1729185p) this;
            if (!(obj instanceof Photo) || !((Photo) obj).A0K) {
                Iterator it = c1729185p.A00.iterator();
                while (it.hasNext()) {
                    C1282862g c1282862gA01 = ((AbstractC188088tg) AbstractC165607oQ.A14(it.next())).A01(context, obj, z);
                    if (c1282862gA01 != null) {
                        return c1282862gA01;
                    }
                }
            }
            return null;
        }
        C1729285q c1729285q = (C1729285q) this;
        if (obj instanceof MediaMessageItem) {
            MediaMessageItem mediaMessageItem = (MediaMessageItem) obj;
            int iAuJ = mediaMessageItem.AuJ();
            boolean z2 = false;
            boolean z3 = true;
            if (iAuJ != 2) {
                z3 = false;
                if (iAuJ == 1) {
                    z2 = true;
                    C273418w.A0G(c1729285q.A00);
                    if (C149516xq.A00(((AbstractC188088tg) c1729285q).A00)) {
                        if (z3) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            if (z) {
                                String strBDX = mediaMessageItem.BDX();
                                sbA0k.append((strBDX == null || strBDX.length() == 0) ? context.getString(2132025450) : C18O.A0f(context, strBDX, 2132025451));
                                sbA0k.append('\n');
                            }
                            sbA0k.append(context.getString(2132029352));
                            return new C1282862g(null, null, EnumC34131dQ.A31, null, sbA0k, context.getString(2132025449), null, false);
                        }
                        if (z2) {
                            return new C1282862g(null, null, null, null, null, null, null, true);
                        }
                    }
                }
            } else {
                C273418w.A0G(c1729285q.A00);
                if (C149516xq.A00(((AbstractC188088tg) c1729285q).A00)) {
                }
            }
        }
        return null;
    }
}
