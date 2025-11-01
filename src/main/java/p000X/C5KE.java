package p000X;

import android.net.Uri;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: X.5KE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5KE implements InterfaceC164917my {
    public final C17980lP A00;
    public final C2F5 A01;
    public final File A02;

    public C5KE(C2F5 c2f5, File file) {
        C24750yX.A0G(file, 1);
        this.A02 = file;
        this.A01 = c2f5;
        C17980lP c17980lP = C17980lP.A00;
        C24750yX.A0C(c17980lP);
        this.A00 = c17980lP;
    }

    public static final File A00(C5KE c5ke, String str) {
        C0MD c0md;
        Locale locale = Locale.US;
        C24750yX.A0D(locale);
        String lowerCase = str.toLowerCase(locale);
        C24750yX.A0C(lowerCase);
        if (lowerCase.startsWith("file://")) {
            c0md = new C0MD();
        } else {
            if (!C24750yX.A0W("msys://", 1, lowerCase)) {
                return AnonymousClass001.A0G(str);
            }
            String strA04 = c5ke.A01.A04(AbstractC93734aB.A0F(str));
            c0md = new C0MD();
            if (strA04 != null) {
                str = strA04;
            }
        }
        c0md.A0H(str);
        return c0md.A0A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.InterfaceC164917my
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public ArrayList AmQ() {
        C16N c16nA05 = AnonymousClass169.A05(this.A02, C0RG.A01);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C16P c16p = new C16P(c16nA05);
        while (c16p.hasNext()) {
            arrayListA0t.add(new C3O5(this, (File) c16p.next()));
        }
        return arrayListA0t;
    }

    @Override // p000X.InterfaceC164917my
    public void AFG() {
        C3O5 c3o5;
        Iterator it = AmQ().iterator();
        while (it.hasNext()) {
            InterfaceC164427m9 interfaceC164427m9 = (InterfaceC164427m9) it.next();
            if ((interfaceC164427m9 instanceof C3O5) && (c3o5 = (C3O5) interfaceC164427m9) != null) {
                File file = c3o5.A00;
                if (!file.getCanonicalPath().equals(this.A02.getCanonicalPath()) && file.delete()) {
                    file.length();
                }
            }
        }
    }

    @Override // p000X.InterfaceC164917my
    public boolean AI4(String str, Object obj) {
        C24750yX.A0G(str, 0);
        return A00(this, str).exists();
    }

    @Override // p000X.InterfaceC164917my
    public InterfaceC76133eY BAk(Object obj, String str) {
        InterfaceC76133eY c114045Wp;
        C1283262k c1283262k;
        String strA0b;
        C24750yX.A0G(str, 0);
        File fileA00 = A00(this, str);
        fileA00.exists();
        if (fileA00.exists()) {
            if ((obj instanceof C1283262k) && (c1283262k = (C1283262k) obj) != null && c1283262k.A02) {
                final byte[] bArrA1Z = AbstractC93744aC.A1Z(C24750yX.A03(Uri.fromFile(fileA00)), AnonymousClass062.A05);
                c114045Wp = new InterfaceC76133eY(bArrA1Z) { // from class: X.3Nu
                    public final byte[] A00;

                    {
                        this.A00 = bArrA1Z;
                    }

                    @Override // p000X.InterfaceC76133eY
                    public InputStream Cg3() {
                        return new ByteArrayInputStream(this.A00);
                    }

                    @Override // p000X.InterfaceC76133eY
                    public long size() {
                        return this.A00.length;
                    }
                };
            } else {
                c114045Wp = new C114045Wp(fileA00);
            }
            return c114045Wp;
        }
        List listA0N = AbstractC18130li.A0N(str, new String[]{"/"}, 0);
        if (listA0N.isEmpty() || !AbstractC18140lj.A0d((String) AbstractC12100Xa.A0W(listA0N), "prev.", false)) {
            return null;
        }
        List listA0N2 = AbstractC18130li.A0N(str, new String[]{"/"}, 0);
        if (listA0N2.isEmpty() || !AbstractC18140lj.A0d((String) AbstractC12100Xa.A0W(listA0N2), "prev.", false)) {
            strA0b = "";
        } else {
            ArrayList arrayList = new ArrayList(AbstractC18130li.A0N(str, new String[]{"/"}, 0));
            String str2 = (String) AbstractC12100Xa.A0W(arrayList);
            int size = arrayList.size() - 1;
            if (str2 == null) {
                C24750yX.A0F(str2);
            }
            arrayList.set(size, AbstractC18140lj.A0Z(str2, "prev.", "att."));
            strA0b = AbstractC12100Xa.A0b("/", "", "", arrayList, null, -1);
        }
        return BAk(obj, strA0b);
    }

    @Override // p000X.InterfaceC164917my
    public InterfaceC164117lc BUF(Object obj, final String str) {
        return new InterfaceC164117lc() { // from class: X.3O6
            @Override // p000X.InterfaceC164117lc
            public boolean AFA() {
                return true;
            }

            @Override // p000X.InterfaceC164117lc
            public C114045Wp AGw() throws IOException {
                C5KE c5ke = this.A00;
                long jCurrentTimeMillis = System.currentTimeMillis();
                File fileA00 = C5KE.A00(c5ke, str);
                if (!fileA00.exists()) {
                    throw AnonymousClass001.A0H("Insertion must have happened before calling commit.");
                }
                fileA00.setLastModified(jCurrentTimeMillis);
                return new C114045Wp(fileA00);
            }

            @Override // p000X.InterfaceC164117lc
            public void DMF(InterfaceC75553dF interfaceC75553dF) throws IOException {
                File fileA00 = C5KE.A00(this.A00, str);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(fileA00);
                    try {
                        interfaceC75553dF.DM5(fileOutputStream);
                        fileOutputStream.close();
                    } finally {
                    }
                } catch (IOException e) {
                    throw new IOException(AbstractC10760Rg.A0Z("Failed to open file for writing: ", fileA00.getCanonicalPath()), e);
                }
            }
        };
    }

    @Override // p000X.InterfaceC164917my
    public void Cjq() {
    }

    @Override // p000X.InterfaceC164917my
    public long Cnv(InterfaceC164427m9 interfaceC164427m9) {
        C24750yX.A0G(interfaceC164427m9, 0);
        C114045Wp c114045WpBAi = interfaceC164427m9.BAi();
        C24750yX.A0K(c114045WpBAi, "null cannot be cast to non-null type com.facebook.binaryresource.FileBinaryResource");
        File file = c114045WpBAi.A00;
        if (file.delete()) {
            return file.length();
        }
        return -1L;
    }

    @Override // p000X.InterfaceC164917my
    public long Cnw(String str) {
        C24750yX.A0G(str, 0);
        File fileA00 = A00(this, str);
        if (fileA00.delete()) {
            return fileA00.length();
        }
        return -1L;
    }

    @Override // p000X.InterfaceC164917my
    public boolean isExternal() {
        return false;
    }
}
