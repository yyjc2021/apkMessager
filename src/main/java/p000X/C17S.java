package p000X;

import android.app.Activity;
import com.facebook.katana.app.mainactivity.FbMainActivity;
import com.facebook.perf.background.BackgroundStartupDetector;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.17S, reason: invalid class name */
/* loaded from: classes.dex */
public final class C17S extends AbstractC20310pc {

    /* renamed from: $t */
    public final int f32$t;

    public C17S(int i) {
        this.f32$t = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    @Override // p000X.AbstractC20310pc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object A00() throws IOException {
        StringBuilder sbA0l;
        Process processExec;
        switch (this.f32$t) {
            case 0:
                StringBuilder sb = null;
                try {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    arrayListA0t.add("logcat");
                    arrayListA0t.add("-d");
                    arrayListA0t.add("-t");
                    arrayListA0t.add(String.valueOf(200));
                    processExec = Runtime.getRuntime().exec(AnonymousClass001.A1b(arrayListA0t));
                } catch (IOException e) {
                    e = e;
                    sbA0l = null;
                }
                if (processExec != null && processExec.getInputStream() != null) {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    int length = 0;
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            arrayListA0t2.add(line);
                            length = length + line.length() + 1;
                        } else {
                            sbA0l = AnonymousClass001.A0l(length);
                            for (int i = 0; i < arrayListA0t2.size(); i++) {
                                try {
                                    AnonymousClass001.A1I(sbA0l, (String) arrayListA0t2.get(i));
                                } catch (IOException e2) {
                                    e = e2;
                                    AbstractC23000uN.A00().C3q("DirectCollectLogcat", e, null);
                                    C18960nH.A0H("lacrima", "ErrorReportingCheck.collectLogcat could not retrieve data.", e);
                                    sb = sbA0l;
                                    if (sb != null) {
                                    }
                                }
                            }
                            sb = sbA0l;
                        }
                    }
                }
                return sb != null ? "" : sb.toString();
            case 1:
                return AbstractC20300pb.A00 == 2 ? C20570q8.A05 : C20570q8.A00();
            case 2:
                return C22140sq.A00;
            case 3:
                return new InterfaceC19380ny() { // from class: X.0nz
                    public static final List A01 = AnonymousClass001.A0t();
                    public final C19410o1 A00 = new C19410o1();

                    @Override // p000X.InterfaceC19380ny
                    public synchronized void CxN(C22730tr c22730tr) {
                        this.A00.CxN(c22730tr);
                    }

                    @Override // p000X.InterfaceC19380ny
                    public boolean D81(Activity activity) {
                        C24750yX.A0G(activity, 0);
                        return AbstractC07660Bt.A00 != null && (activity instanceof FbMainActivity) && (BackgroundStartupDetector.Companion.A07() ^ true);
                    }

                    @Override // p000X.InterfaceC19380ny
                    public Integer Af2() {
                        return this.A00.Af2();
                    }
                };
            case 4:
                String str = C17890lF.A00().A00;
                return str == null ? "" : str;
            case 5:
                String strA04 = C17890lF.A00().A04();
                return strA04 == null ? "" : strA04;
            default:
                return null;
        }
    }
}
