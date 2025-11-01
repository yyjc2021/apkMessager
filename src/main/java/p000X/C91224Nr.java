package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.io.Serializable;

/* renamed from: X.4Nr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C91224Nr implements Serializable {
    public static final long serialVersionUID = 2;
    public transient Object A00;
    public String _desc;
    public String _fieldName;
    public int _index = -1;

    private String A00() {
        char c;
        String str = this._desc;
        if (str != null) {
            return str;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Object obj = this.A00;
        if (obj != null) {
            Class<?> componentType = obj instanceof Class ? (Class) obj : obj.getClass();
            int i = 0;
            while (componentType.isArray()) {
                componentType = componentType.getComponentType();
                i++;
            }
            String name = componentType.getName();
            while (true) {
                sbA0k.append(name);
                i--;
                if (i < 0) {
                    break;
                }
                name = "[]";
            }
        } else {
            sbA0k.append(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
        }
        sbA0k.append('[');
        String str2 = this._fieldName;
        if (str2 != null) {
            c = '\"';
            sbA0k.append('\"');
            sbA0k.append(str2);
        } else {
            int i2 = this._index;
            if (i2 >= 0) {
                sbA0k.append(i2);
                sbA0k.append(']');
                String string = sbA0k.toString();
                this._desc = string;
                return string;
            }
            c = '?';
        }
        sbA0k.append(c);
        sbA0k.append(']');
        String string2 = sbA0k.toString();
        this._desc = string2;
        return string2;
    }

    public String toString() {
        return A00();
    }

    public Object writeReplace() {
        A00();
        return this;
    }
}
