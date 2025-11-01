package p000X;

import com.facebook.analytics.NewAnalyticsSamplingPolicyConfig;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.common.dextricks.DexStore;
import com.facebook.flexiblesampling.BaseSamplingPolicyConfig;
import com.mapbox.mapboxsdk.BuildConfig;
import java.io.File;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.40I, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C40I implements Iterator {
    public int A00;
    public C40X A01;
    public InterfaceC93714a9 A02;
    public File A03;
    public boolean A04;
    public final int A05;
    public final long A06 = (C77303iP.A00() / C77303iP.A00) - 7;
    public final long A07 = (C77303iP.A00() / C77303iP.A01) - 168;
    public final C44P A08;
    public final C40J A09;
    public final C40F A0A;
    public final C40E A0B;
    public final String A0C;
    public final boolean A0D;

    public C40I(C44P c44p, C40F c40f, C40E c40e, File file, String str, int i, boolean z, boolean z2) {
        this.A09 = new C40J(file, z2);
        this.A0A = c40f;
        this.A0B = c40e;
        this.A05 = i;
        this.A08 = c44p;
        this.A0C = str;
        this.A0D = z;
    }

    public static void A00(File file) {
        if (!file.isDirectory()) {
            C18960nH.A0O("FileBatchPayloadIterator", "%s: not a directory, deleting anyway...", file);
        }
        file.delete();
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws NumberFormatException {
        final InterfaceC93714a9 interfaceC93714a9;
        long j;
        long j2;
        if (!this.A04) {
            this.A04 = true;
            InterfaceC93714a9 interfaceC93714a92 = null;
            final C40V c40v = new C40V();
            final ArrayList arrayList = new ArrayList(4);
            AbstractC91004Mr abstractC91004Mr = null;
            int length = 0;
            while (true) {
                C40J c40j = this.A09;
                if (!c40j.hasNext()) {
                    break;
                }
                if (!c40j.hasNext()) {
                    throw new IllegalStateException();
                }
                C40W c40w = c40j.A00;
                c40j.A00 = null;
                c40j.A01 = false;
                if (c40w == null) {
                    AnonymousClass066.A00(c40w);
                    throw C0RU.createAndThrow();
                }
                AbstractC91004Mr abstractC91004Mr2 = c40w.A01;
                int i = c40w.A00;
                if (i != 1) {
                    if (i == 2) {
                        if (abstractC91004Mr != null) {
                            File file = abstractC91004Mr2.A00;
                            A00(file);
                            if (abstractC91004Mr.A00.equals(file)) {
                                abstractC91004Mr = null;
                            }
                        } else {
                            c40v.A00.add(abstractC91004Mr2);
                        }
                        if (abstractC91004Mr2 instanceof C40Q) {
                            this.A0B.A00.A07.put(abstractC91004Mr2.A00.getName(), this.A03);
                            this.A03 = null;
                        }
                    } else if (abstractC91004Mr != null) {
                        File file2 = abstractC91004Mr2.A00;
                        C42L c42lA02 = this.A01.A02(file2);
                        try {
                            if (c42lA02.A0A(this)) {
                                try {
                                    if (file2.delete()) {
                                        c42lA02.A07(this);
                                        c42lA02.A02();
                                    } else {
                                        c42lA02.A06(this);
                                    }
                                } finally {
                                }
                            }
                        } finally {
                            c42lA02.A05();
                        }
                    } else {
                        File file3 = abstractC91004Mr2.A00;
                        if (file3.length() == 0) {
                            file3.getName();
                        } else {
                            C863040b c863040b = new C863040b(this.A08, this.A0A, this.A01, file3, this.A0C, this.A0D);
                            arrayList.add(c863040b);
                            length = (int) (length + c863040b.A02.length());
                            this.A03 = file3;
                        }
                    }
                } else if (abstractC91004Mr2 instanceof C40Q) {
                    this.A01 = C40X.A00(!abstractC91004Mr2.A00.getName().equals(AbstractC056202d.A00()));
                } else if (abstractC91004Mr2 instanceof C4PR) {
                    if (abstractC91004Mr2 instanceof C40O) {
                        j = this.A06;
                    } else {
                        if (!(abstractC91004Mr2 instanceof C40N)) {
                            throw AnonymousClass002.A05(abstractC91004Mr2, "directoryNode=", AnonymousClass001.A0k());
                        }
                        j = this.A07;
                    }
                    try {
                        j2 = Long.parseLong(abstractC91004Mr2.A00.getName());
                    } catch (NumberFormatException unused) {
                        AbstractC19000nL.A02("BatchDirectoryStructureIterator", AbstractC10760Rg.A0Z("Failed to parse timestamp from directory name: ", abstractC91004Mr2.A00.getName()));
                    }
                    if (j2 < 0 || j2 < j) {
                        abstractC91004Mr = abstractC91004Mr2;
                    }
                }
                if (length != 0 && length >= this.A05) {
                    break;
                }
            }
            int size = arrayList.size();
            if (size > 0) {
                this.A00 += size;
                if (size > 1) {
                    arrayList.size();
                    final C40F c40f = this.A0A;
                    interfaceC93714a9 = new InterfaceC93714a9(c40f, arrayList) { // from class: X.40e
                        public final C40F A00;
                        public final List A01;
                        public volatile boolean A02;

                        {
                            if (arrayList.isEmpty()) {
                                throw AnonymousClass001.A0L("payloads cannot be empty");
                            }
                            this.A01 = arrayList;
                            this.A00 = c40f;
                        }

                        @Override // p000X.C4ZX
                        public String Ani() {
                            return ((C863040b) this.A01.get(0)).A03;
                        }

                        @Override // p000X.InterfaceC93714a9
                        public boolean BRZ() {
                            return this.A02;
                        }

                        @Override // p000X.C4ZX
                        public boolean BZN() {
                            return true;
                        }

                        @Override // p000X.C4ZX
                        public void BiU() {
                            List list = this.A01;
                            int size2 = list.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((AbstractC91024Mt) list.get(i2)).BiU();
                            }
                        }

                        @Override // p000X.C4ZX
                        public boolean D8S() {
                            return ((C863040b) this.A01.get(0)).A05;
                        }

                        @Override // p000X.C4ZX
                        public void DMV(Writer writer) throws IOException {
                            if (!this.A02) {
                                List list = this.A01;
                                int size2 = list.size();
                                for (int i2 = 0; i2 < size2; i2++) {
                                    ((AbstractC91024Mt) list.get(i2)).A03();
                                }
                                this.A02 = true;
                            }
                            char c = 2;
                            writer.write(123);
                            writer.write("\"batches\":[");
                            List list2 = this.A01;
                            int size3 = list2.size();
                            for (int i3 = 0; i3 < size3; i3++) {
                                AbstractC91024Mt abstractC91024Mt = (AbstractC91024Mt) list2.get(i3);
                                if (c != 2) {
                                    writer.write(44);
                                } else {
                                    c = 3;
                                }
                                if (!abstractC91024Mt.BRZ()) {
                                    abstractC91024Mt.A03();
                                }
                                abstractC91024Mt.A04(writer);
                                writer.write(93);
                                writer.write(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
                                writer.flush();
                            }
                            C40F c40f2 = this.A00;
                            writer.write("],");
                            C06T c06tA02 = c40f2.A02.A02();
                            try {
                                c40f2.A01.A00(c06tA02.A0D("request_info"));
                                C40H c40h = c40f2.A00;
                                if (c40h != null) {
                                    C06T c06tA0D = c06tA02.A0D(DexStore.CONFIG_FILENAME);
                                    c40h.A00(c06tA0D);
                                    NewAnalyticsSamplingPolicyConfig newAnalyticsSamplingPolicyConfig = (NewAnalyticsSamplingPolicyConfig) ((BaseSamplingPolicyConfig) c40h.A00);
                                    ((C1LI) newAnalyticsSamplingPolicyConfig.A01.get()).A00.get();
                                    C06T.A00(c06tA0D, BuildConfig.VERSION_NAME, "app_ver");
                                    C06T.A00(c06tA0D, (String) newAnalyticsSamplingPolicyConfig.A04.get(), "uid");
                                }
                                C06U.A00().A04(c06tA02, writer);
                                c06tA02.A02();
                                writer.write(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
                            } catch (Throwable th) {
                                c06tA02.A02();
                                throw th;
                            }
                        }

                        @Override // p000X.InterfaceC93714a9
                        public void unlock() {
                            List list = this.A01;
                            int size2 = list.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((AbstractC91024Mt) list.get(i2)).unlock();
                            }
                            this.A02 = false;
                        }
                    };
                } else {
                    interfaceC93714a9 = (InterfaceC93714a9) arrayList.get(0);
                }
                interfaceC93714a92 = new InterfaceC93714a9(interfaceC93714a9, c40v) { // from class: X.40f
                    public final InterfaceC93714a9 A00;
                    public final C40V A01;

                    {
                        this.A00 = interfaceC93714a9;
                        this.A01 = c40v;
                    }

                    @Override // p000X.C4ZX
                    public String Ani() {
                        return this.A00.Ani();
                    }

                    @Override // p000X.InterfaceC93714a9
                    public boolean BRZ() {
                        return this.A00.BRZ();
                    }

                    @Override // p000X.C4ZX
                    public boolean BZN() {
                        return this.A00.BZN();
                    }

                    @Override // p000X.C4ZX
                    public void BiU() {
                        File file4;
                        boolean zEquals;
                        this.A00.BiU();
                        C40V c40v2 = this.A01;
                        String strValueOf = String.valueOf(C77303iP.A00() / C77303iP.A00);
                        String strValueOf2 = String.valueOf(C77303iP.A00() / C77303iP.A01);
                        ArrayList arrayList2 = c40v2.A00;
                        int size2 = arrayList2.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            AbstractC91004Mr abstractC91004Mr3 = (AbstractC91004Mr) arrayList2.get(i2);
                            if (abstractC91004Mr3 instanceof C40N) {
                                file4 = abstractC91004Mr3.A00;
                                zEquals = file4.getName().equals(strValueOf2);
                            } else {
                                boolean z = abstractC91004Mr3 instanceof C40O;
                                file4 = abstractC91004Mr3.A00;
                                if (z) {
                                    zEquals = file4.getName().equals(strValueOf);
                                }
                                C40I.A00(file4);
                            }
                            if (!zEquals) {
                                C40I.A00(file4);
                            }
                        }
                        arrayList2.clear();
                    }

                    @Override // p000X.C4ZX
                    public boolean D8S() {
                        return this.A00.D8S();
                    }

                    @Override // p000X.C4ZX
                    public void DMV(Writer writer) {
                        this.A00.DMV(writer);
                    }

                    @Override // p000X.InterfaceC93714a9
                    public void unlock() {
                        this.A00.unlock();
                    }
                };
            }
            this.A02 = interfaceC93714a92;
        }
        return this.A02 != null;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        if (!hasNext()) {
            throw new IllegalStateException();
        }
        InterfaceC93714a9 interfaceC93714a9 = this.A02;
        this.A04 = false;
        this.A02 = null;
        return interfaceC93714a9;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass001.A0q("File removal should be accomplished via markSuccessful");
    }
}
