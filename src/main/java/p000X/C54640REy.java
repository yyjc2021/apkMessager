package p000X;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.REy */
/* loaded from: classes10.dex */
public final class C54640REy implements InterfaceC55756Ro0, Cloneable {
    public static final C54640REy A02 = new C54640REy();
    public List A01 = Collections.emptyList();
    public List A00 = Collections.emptyList();

    public static boolean A00(Class cls) {
        if (Enum.class.isAssignableFrom(cls) || (cls.getModifiers() & 8) != 0) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    public /* bridge */ /* synthetic */ Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw AnonymousClass001.A0J(e);
        }
    }

    @Override // p000X.InterfaceC55756Ro0
    public TypeAdapter create(Gson gson, TypeToken typeToken) {
        if (A00(typeToken.rawType)) {
            return new PR3(gson, this, typeToken);
        }
        Iterator it = this.A01.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("shouldSkipClass");
        }
        Iterator it2 = this.A00.iterator();
        if (!it2.hasNext()) {
            return null;
        }
        it2.next();
        throw AnonymousClass001.A0R("shouldSkipClass");
    }
}
