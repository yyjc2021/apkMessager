package p000X;

import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.4Ns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC91234Ns extends C4R4 {
    public transient String A00;
    public final Collection _propertyIds;
    public final String _propertyName;
    public final Class _referringClass;

    public AbstractC91234Ns(C83703uc c83703uc, AbstractC78133k5 abstractC78133k5, Class cls, String str, String str2, Collection collection) {
        super(str, null);
        this._location = c83703uc;
        super.A00 = abstractC78133k5;
        this._referringClass = cls;
        this._propertyName = str2;
        this._propertyIds = collection;
    }

    @Override // p000X.AbstractC79203mA
    public String A07() {
        Collection collection;
        String str = this.A00;
        if (str != null || (collection = this._propertyIds) == null) {
            return str;
        }
        StringBuilder sbA0l = AnonymousClass001.A0l(100);
        int size = collection.size();
        if (size != 1) {
            sbA0l.append(" (");
            sbA0l.append(size);
            sbA0l.append(" known properties: ");
            Iterator it = this._propertyIds.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                sbA0l.append('\"');
                sbA0l.append(String.valueOf(it.next()));
                sbA0l.append('\"');
                if (sbA0l.length() > 1000) {
                    sbA0l.append(" [truncated]");
                    break;
                }
                if (it.hasNext()) {
                    sbA0l.append(", ");
                }
            }
        } else {
            sbA0l.append(" (one known property: \"");
            sbA0l.append(String.valueOf(this._propertyIds.iterator().next()));
            sbA0l.append('\"');
        }
        String strA0e = AnonymousClass001.A0e("])", sbA0l);
        this.A00 = strA0e;
        return strA0e;
    }
}
