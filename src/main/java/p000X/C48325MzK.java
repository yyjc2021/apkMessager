package p000X;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.MzK */
/* loaded from: classes9.dex */
public final class C48325MzK {
    public final List A00 = AnonymousClass001.A0t();
    public final List A01 = AnonymousClass001.A0t();

    public final void A00(FileWriter fileWriter) throws IOException {
        fileWriter.write("LOGS\n----\n\n");
        List list = this.A00;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fileWriter.write(AbstractC10760Rg.A0M(AnonymousClass001.A0h(it), '\n'));
        }
        if (!list.isEmpty()) {
            fileWriter.write("\n");
        }
        fileWriter.write("THROWABLES\n----------\n\n");
        List<Throwable> list2 = this.A01;
        for (Throwable th : list2) {
            StringBuilder sbA0o = AbstractC44811L6q.A0o(th);
            sbA0o.append('\n');
            ECJ.A1E(fileWriter, sbA0o);
            C09U c09uA00 = C09T.A00(th.getStackTrace());
            while (c09uA00.hasNext()) {
                Object next = c09uA00.next();
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append('\t');
                sbA0k.append(next);
                sbA0k.append('\n');
                ECJ.A1E(fileWriter, sbA0k);
            }
            fileWriter.write("\n");
        }
        if (list2.isEmpty()) {
            return;
        }
        fileWriter.write("\n");
    }
}
