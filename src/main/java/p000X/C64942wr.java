package p000X;

import android.database.sqlite.SQLiteStatement;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Map;

/* renamed from: X.2wr */
/* loaded from: classes2.dex */
public final class C64942wr implements InterfaceC17060jZ {
    public SQLiteStatement A00;
    public boolean A01;
    public final Deque A03 = new ArrayDeque(2);
    public final Map A02 = AnonymousClass001.A0w();

    @NeverInline
    public C64942wr() {
    }

    @Override // p000X.InterfaceC17060jZ
    public void Ci0(File file) {
        Deque deque = this.A03;
        if (deque.isEmpty()) {
            return;
        }
        deque.pop();
    }

    @Override // p000X.InterfaceC17060jZ
    public void Ci9(File file) {
        Deque deque = this.A03;
        if (deque.size() >= 2) {
            C18960nH.A0C(C64942wr.class, "unexpected directory %s", file.getPath());
        }
        if (this.A01) {
            this.A01 = false;
        } else {
            deque.push(file.getName());
        }
    }

    @Override // p000X.InterfaceC17060jZ
    public void DLB(File file) {
        Class<C64942wr> cls;
        Object[] objArr;
        String str;
        Deque deque = this.A03;
        if (deque.size() != 2) {
            cls = C64942wr.class;
            objArr = new Object[]{file.getPath()};
            str = "unexpected file %s";
        } else {
            Splitter splitterM408on = Splitter.m408on('.');
            String name = file.getName();
            if (name == null) {
                Preconditions.checkNotNull(name);
                throw C0RU.createAndThrow();
            }
            ArrayList arrayListA02 = AbstractC29301Ir.A02(new Splitter.C04045(splitterM408on, name));
            if (arrayListA02.size() == 2 && EnumC142866mB.A00.get(arrayListA02.get(0)) != null) {
                String strA0Z = AbstractC10760Rg.A0Z((String) deque.getFirst(), (String) arrayListA02.get(0));
                Map map = this.A02;
                if (map.containsKey(strA0Z)) {
                    Number numberA0m = C18N.A0m(strA0Z, map);
                    long jLongValue = numberA0m != null ? numberA0m.longValue() : 0L;
                    long jLastModified = file.lastModified();
                    cls = C64942wr.class;
                    objArr = new Object[]{deque.getFirst(), arrayListA02.get(0)};
                    if (jLongValue > jLastModified) {
                        str = "A more recent file was found for sticker id %s asset type %s, using that file.";
                    } else {
                        C18960nH.A0C(cls, "Replacing less recent file for sticker id %s asset type %s.", objArr);
                    }
                }
                SQLiteStatement sQLiteStatement = this.A00;
                if (sQLiteStatement != null) {
                    sQLiteStatement.clearBindings();
                }
                SQLiteStatement sQLiteStatement2 = this.A00;
                if (sQLiteStatement2 != null) {
                    sQLiteStatement2.bindString(1, (String) deque.getLast());
                }
                SQLiteStatement sQLiteStatement3 = this.A00;
                if (sQLiteStatement3 != null) {
                    sQLiteStatement3.bindString(2, (String) deque.getFirst());
                }
                SQLiteStatement sQLiteStatement4 = this.A00;
                if (sQLiteStatement4 != null) {
                    sQLiteStatement4.bindString(3, (String) arrayListA02.get(0));
                }
                SQLiteStatement sQLiteStatement5 = this.A00;
                if (sQLiteStatement5 != null) {
                    sQLiteStatement5.bindString(4, AbstractC10760Rg.A0Z("image/", (String) arrayListA02.get(1)));
                }
                SQLiteStatement sQLiteStatement6 = this.A00;
                if (sQLiteStatement6 != null) {
                    sQLiteStatement6.bindString(5, file.getPath());
                }
                SQLiteStatement sQLiteStatement7 = this.A00;
                if (sQLiteStatement7 != null) {
                    AbstractC058503g.A00(288004993);
                    sQLiteStatement7.execute();
                    AbstractC058503g.A00(14156912);
                }
                C18960nH.A0C(C64942wr.class, "Inserted %s asset for sticker id %s into db.", arrayListA02.get(0), deque.getFirst());
                map.put(strA0Z, Long.valueOf(file.lastModified()));
                return;
            }
            cls = C64942wr.class;
            objArr = new Object[]{file.getPath()};
            str = "unexpected file name %s";
        }
        C18960nH.A0C(cls, str, objArr);
    }
}
