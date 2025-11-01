package p000X;

import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Deprecated;

@Deprecated(message = "")
/* renamed from: X.1HE, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1HE implements C4DH, InterfaceC89024Dd {
    public C1HG A00;
    public InterfaceC89024Dd A01;
    public Comparator A02;

    @Override // p000X.InterfaceC89024Dd
    public InterfaceC883849v AII(C4KT c4kt) {
        C24750yX.A0G(c4kt, 0);
        InterfaceC89024Dd interfaceC89024Dd = this.A01;
        if (interfaceC89024Dd != null) {
            return interfaceC89024Dd.AII(c4kt);
        }
        C24750yX.A0O("caskPluginMapper");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4DH
    @Deprecated(message = "")
    public File AWE(C1S5 c1s5) {
        C1HG c1hg = this.A00;
        if (c1hg == null) {
            throw C18O.A0W("Base Cask not initialized ", "tempfiles");
        }
        C24750yX.A0G(c1s5, 0);
        String strA00 = AbstractC118035gp.A00("tempfiles", c1s5.A02, c1s5.A00);
        if (strA00.length() == 0) {
            throw AbstractC10760Rg.A04("Invalid Relative Path = ", strA00);
        }
        File fileA0F = AnonymousClass001.A0F(c1hg.A00, strA00);
        ArrayList arrayListA0v = AnonymousClass001.A0v(c1s5.A04.values());
        if (!arrayListA0v.isEmpty()) {
            LinkedList<Pair> linkedListA11 = C18N.A11();
            Iterator it = arrayListA0v.iterator();
            while (it.hasNext()) {
                C4KT c4kt = (C4KT) it.next();
                InterfaceC883849v interfaceC883849vAII = AII(c4kt);
                if (interfaceC883849vAII == null) {
                    Cc2(c1s5, c4kt);
                } else if (interfaceC883849vAII instanceof InterfaceC89724Gl) {
                    linkedListA11.add(new Pair(c4kt, interfaceC883849vAII));
                }
            }
            Comparator comparator = this.A02;
            if (comparator == null) {
                C24750yX.A0O("pluginDataComparator");
                throw C0RU.createAndThrow();
            }
            C0VB.A02(linkedListA11, comparator);
            for (Pair pair : linkedListA11) {
                InterfaceC89724Gl interfaceC89724Gl = (InterfaceC89724Gl) pair.second;
                Object obj = pair.first;
                C24750yX.A0B(obj);
                String strCgc = interfaceC89724Gl.Cgc(c1s5, (C4KT) obj);
                if (strCgc != null && strCgc.length() != 0) {
                    fileA0F = AnonymousClass001.A0F(fileA0F, strCgc);
                }
            }
        }
        if (!fileA0F.isDirectory()) {
            fileA0F.mkdirs();
        }
        C1S9.A00(this, c1s5, fileA0F);
        return fileA0F;
    }

    @Override // p000X.InterfaceC89024Dd
    public void Cc2(C1S5 c1s5, C4KT c4kt) {
        C24750yX.A0G(c4kt, 1);
        InterfaceC89024Dd interfaceC89024Dd = this.A01;
        if (interfaceC89024Dd == null) {
            C24750yX.A0O("caskPluginMapper");
            throw C0RU.createAndThrow();
        }
        interfaceC89024Dd.Cc2(c1s5, c4kt);
    }

    @Override // p000X.C4DH
    @Deprecated(message = "")
    public File Cma(C1S5 c1s5, File file) {
        C24750yX.A0G(file, 0);
        C1S9.A00(this, c1s5, file);
        return file;
    }
}
