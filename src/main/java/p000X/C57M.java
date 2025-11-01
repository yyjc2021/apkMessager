package p000X;

import com.fasterxml.jackson.databind.ser.std.DateSerializer;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

/* renamed from: X.57M, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C57M implements Serializable {
    public static final C57N A00;
    public static final C57M A01;
    public static final long serialVersionUID = 1;
    public final Map _sqlDeserializers;
    public final Map _sqlSerializers;
    public static final Class A03 = Node.class;
    public static final Class A02 = Document.class;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    static {
        C57N c57n = null;
        try {
            c57n = C57N.A00;
        } catch (Throwable th) {
            C38021kl.A00(th);
        }
        A00 = c57n;
        A01 = new C57M();
    }

    public C57M() {
        HashMap map = new HashMap();
        this._sqlDeserializers = map;
        map.put("java.sql.Date", "com.fasterxml.jackson.databind.deser.std.DateDeserializers$SqlDateDeserializer");
        map.put("java.sql.Timestamp", "com.fasterxml.jackson.databind.deser.std.DateDeserializers$TimestampDeserializer");
        HashMap map2 = new HashMap();
        this._sqlSerializers = map2;
        map2.put("java.sql.Timestamp", DateSerializer.A00);
        map2.put("java.sql.Date", "com.fasterxml.jackson.databind.ser.std.SqlDateSerializer");
        map2.put("java.sql.Time", "com.fasterxml.jackson.databind.ser.std.SqlTimeSerializer");
        map2.put("java.sql.Blob", "com.fasterxml.jackson.databind.ext.SqlBlobSerializer");
        map2.put("javax.sql.rowset.serial.SerialBlob", "com.fasterxml.jackson.databind.ext.SqlBlobSerializer");
    }

    public static Object A00(AbstractC38111ku abstractC38111ku, String str) throws Throwable {
        try {
            Class<?> cls = Class.forName(str);
            try {
                return C38991mN.A03(cls, false);
            } catch (Throwable th) {
                C38021kl.A00(th);
                throw AnonymousClass001.A0P(AbstractC10760Rg.A16("Failed to create instance of `", cls.getName(), "` for handling values of type ", C38991mN.A04(abstractC38111ku), ", problem: (", AnonymousClass001.A0Y(th), ") ", th.getMessage()));
            }
        } catch (Throwable th2) {
            C38021kl.A00(th2);
            throw AnonymousClass001.A0P(AbstractC10760Rg.A16("Failed to find class `", str, "` for handling values of type ", C38991mN.A04(abstractC38111ku), ", problem: (", AnonymousClass001.A0Y(th2), ") ", th2.getMessage()));
        }
    }
}
