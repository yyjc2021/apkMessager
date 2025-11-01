package p000X;

import android.net.Uri;
import com.facebook.common.json.FBJsonSelfDeserializer;
import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.TreeFragmentModelBase64Deserializer;
import com.facebook.common.json.TypeModelBase64Deserializer;
import com.facebook.common.json.UriDeserializer;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.std.JsonNodeDeserializer;
import com.fasterxml.jackson.databind.deser.std.StringDeserializer;
import com.fasterxml.jackson.databind.deser.std.TokenBufferDeserializer;
import com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.1nQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC39401nQ {
    public static final FbJsonDeserializer A00;
    public static final ConcurrentMap A01;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        A01 = concurrentHashMap;
        A00 = new FbJsonDeserializer();
        concurrentHashMap.put(AbstractC38141kx.class, JsonNodeDeserializer.A00);
        concurrentHashMap.put(String.class, StringDeserializer.A00);
        concurrentHashMap.put(Integer.class, C39411nU.A00(Integer.class, Integer.class.getName()));
        concurrentHashMap.put(Long.class, C39411nU.A00(Long.class, Long.class.getName()));
        concurrentHashMap.put(Boolean.class, C39411nU.A00(Boolean.class, Boolean.class.getName()));
        concurrentHashMap.put(Float.class, C39411nU.A00(Float.class, Float.class.getName()));
        concurrentHashMap.put(Double.class, C39411nU.A00(Double.class, Double.class.getName()));
        concurrentHashMap.put(Uri.class, new UriDeserializer());
        concurrentHashMap.put(C39121mv.class, new TokenBufferDeserializer());
        concurrentHashMap.put(Object.class, new UntypedObjectDeserializer((AbstractC38111ku) null, (AbstractC38111ku) null));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JsonDeserializer A00(Class cls) {
        JsonDeserializer jsonDeserializer;
        JsonDeserializer jsonDeserializer2;
        FbJsonDeserializer fBJsonSelfDeserializer;
        ConcurrentMap concurrentMap = A01;
        JsonDeserializer jsonDeserializer3 = (JsonDeserializer) concurrentMap.get(cls);
        JsonDeserializer jsonDeserializer4 = A00;
        if (jsonDeserializer3 == jsonDeserializer4) {
            return null;
        }
        if (jsonDeserializer3 != null) {
            return jsonDeserializer3;
        }
        if (!InterfaceC39431ne.class.isAssignableFrom(cls)) {
            if (InterfaceC39441nf.class.isAssignableFrom(cls)) {
                TreeFragmentModelBase64Deserializer treeFragmentModelBase64Deserializer = new TreeFragmentModelBase64Deserializer();
                treeFragmentModelBase64Deserializer.A00 = cls;
                jsonDeserializer = treeFragmentModelBase64Deserializer;
            } else {
                if (!InterfaceC39451ng.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    try {
                        jsonDeserializer2 = (JsonDeserializer) Class.forName(name.replace('$', '_').concat("Deserializer")).newInstance();
                        jsonDeserializer = jsonDeserializer2;
                    } catch (ClassNotFoundException | ExceptionInInitializerError | IllegalAccessException | InstantiationException | NoClassDefFoundError unused) {
                    }
                    if (jsonDeserializer2 == null) {
                        try {
                            jsonDeserializer = (JsonDeserializer) Class.forName(name.concat("$Deserializer")).newInstance();
                            if (jsonDeserializer != null) {
                                jsonDeserializer = jsonDeserializer;
                            }
                        } catch (ClassNotFoundException | ExceptionInInitializerError | IllegalAccessException | InstantiationException | NoClassDefFoundError unused2) {
                            jsonDeserializer = null;
                        }
                    } else if (jsonDeserializer != null) {
                    }
                    concurrentMap.putIfAbsent(cls, jsonDeserializer4);
                    return jsonDeserializer;
                }
                fBJsonSelfDeserializer = new FBJsonSelfDeserializer();
            }
            jsonDeserializer4 = jsonDeserializer;
            concurrentMap.putIfAbsent(cls, jsonDeserializer4);
            return jsonDeserializer;
        }
        fBJsonSelfDeserializer = new TypeModelBase64Deserializer();
        fBJsonSelfDeserializer.A00 = cls;
        jsonDeserializer = fBJsonSelfDeserializer;
        jsonDeserializer4 = jsonDeserializer;
        concurrentMap.putIfAbsent(cls, jsonDeserializer4);
        return jsonDeserializer;
    }
}
