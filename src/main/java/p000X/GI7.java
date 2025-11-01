package p000X;

import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class GI7 {
    public final InterfaceC12750aj A01 = EGU.A00(this, 3);
    public final InterfaceC12750aj A00 = EGU.A00(this, 4);

    public static JSONObject A00(Collection collection) throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            User userA0Z = C18N.A0Z(it);
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            jSONObjectA152.put("user_key", userA0Z.A0n.toString());
            Name name = userA0Z.A0a;
            jSONObjectA152.put("first_name", name.firstName);
            jSONObjectA152.put("last_name", name.lastName);
            jSONObjectA152.put("display_name", name.displayName);
            jSONObjectA152.put(AnonymousClass000.A00(73), userA0Z.A1j);
            jSONObjectA152.put(AbstractC93724aA.A00(372), userA0Z.A1e);
            jSONObjectA152.put(AbstractC93724aA.A00(1248), userA0Z.A1i);
            jSONObjectA152.put("is_partial", userA0Z.A2E);
            jSONObjectA152.put("messaging_actor_type", userA0Z.A0X.toString());
            int i2 = i + 1;
            jSONObjectA15.put(String.valueOf(i), jSONObjectA152);
            if (i2 >= 100) {
                break;
            }
            i = i2;
        }
        return jSONObjectA15;
    }
}
