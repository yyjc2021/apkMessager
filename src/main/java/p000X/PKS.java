package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public final class PKS extends RDG implements Serializable {
    public static final long serialVersionUID = 1;
    public boolean _caseInsensitive;
    public AbstractC63372to _config;
    public Map _idToType;
    public ConcurrentHashMap _typeToId;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String A00(Class cls) {
        String name;
        if (cls == null) {
            return null;
        }
        String name2 = cls.getName();
        String str = (String) this._typeToId.get(name2);
        if (str != null) {
            return str;
        }
        Class cls2 = this._typeFactory.A0A(cls)._class;
        AbstractC63372to abstractC63372to = this._config;
        if (abstractC63372to.A08()) {
            name = this._config.A02().A0q(abstractC63372to.A05(AbstractC76803hP.A0D(abstractC63372to, cls2)).A07);
            if (name == null) {
                name = cls2.getName();
                int iMax = Math.max(name.lastIndexOf(46), name.lastIndexOf(36));
                if (iMax >= 0) {
                    name = AnonymousClass001.A0W(iMax, name);
                }
            }
        }
        this._typeToId.put(name2, name);
        return name;
    }

    @Override // p000X.InterfaceC55923RsT
    public String AjZ() {
        TreeSet treeSet = new TreeSet();
        Iterator itA12 = AnonymousClass001.A12(this._idToType);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (((AbstractC38111ku) entryA13.getValue()).A0Y()) {
                treeSet.add(entryA13.getKey());
            }
        }
        return treeSet.toString();
    }

    @Override // p000X.InterfaceC55923RsT
    public String BSr(Object obj) {
        return A00(obj.getClass());
    }

    @Override // p000X.InterfaceC55923RsT
    public String BSs(Class cls, Object obj) {
        if (obj != null) {
            cls = obj.getClass();
        }
        return A00(cls);
    }

    @Override // p000X.InterfaceC55923RsT
    public AbstractC38111ku DGD(C4HE c4he, String str) {
        if (this._caseInsensitive) {
            str = str.toLowerCase();
        }
        return (AbstractC38111ku) this._idToType.get(str);
    }

    public String toString() {
        return String.format("[%s; id-to-type=%s]", AnonymousClass001.A0Y(this), this._idToType);
    }
}
