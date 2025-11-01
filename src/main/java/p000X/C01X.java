package p000X;

import android.content.Context;
import android.util.Log;
import com.facebook.profilo.config.p098v2.Config;
import com.facebook.profilo.config.p098v2.ConfigException;
import com.facebook.profilo.config.p098v2.ConfigParser;
import dalvik.annotation.optimization.NeverInline;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* renamed from: X.01X */
/* loaded from: classes.dex */
public final class C01X implements C0MM {
    public InterfaceC24740yW A00;
    public File A01;
    public Integer A02 = C0RG.A00;
    public String A03;
    public C0Mj A04;
    public volatile boolean A05;

    public void A04() {
        this.A05 = true;
    }

    public static String A00(File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                byte[] bArr = new byte[(int) file.length()];
                bufferedInputStream.read(bArr);
                String str = new String(bArr, Charset.forName("UTF-8"));
                bufferedInputStream.close();
                return str;
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static boolean A02(File file, String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            try {
                bufferedOutputStream.write(str.getBytes(Charset.forName("UTF-8")));
                bufferedOutputStream.close();
                return true;
            } finally {
            }
        } catch (IOException unused) {
            return false;
        }
    }

    public int A03() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        C055401p c055401p = C055401p.A0C;
        if (c055401p == null) {
            return 0;
        }
        AbstractC09650Lw abstractC09650Lw = (AbstractC09650Lw) ((C0KV) c055401p.A01.get(C00A.A01));
        if (abstractC09650Lw == null) {
            return 0;
        }
        C0Mj c0MjAq0 = Aq0();
        int i = ((AnonymousClass022) abstractC09650Lw.A07(c0MjAq0)).A01;
        if (i != -1) {
            return c0MjAq0.getTraceConfigTriggerParamInt(i, "qpl", "start", "trigger.qpl.marker");
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.C0MM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0Mj Aq0() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        File file;
        String strA00;
        InterfaceC24740yW interfaceC24740yW;
        String str;
        C0Mj c0Mj;
        File fileCreateTempFile;
        boolean zRenameTo;
        InterfaceC24740yW interfaceC24740yW2;
        C0Mj c0Mj2 = this.A04;
        if (c0Mj2 != null) {
            return c0Mj2;
        }
        int iIntValue = this.A02.intValue();
        try {
            if (iIntValue == 0) {
                File file2 = this.A01;
                file = new File(file2, "ProfiloInitFileConfig.json");
                if (!file.exists()) {
                    file = new File(file2, "ProfiloInitFileConfig.json.bak");
                }
                if (!file.exists()) {
                    file = new File(file2, "ProfiloOverride.json");
                }
            } else {
                if (iIntValue != 1) {
                    strA00 = this.A03;
                    interfaceC24740yW = this.A00;
                    if (interfaceC24740yW != null) {
                        interfaceC24740yW.Bx4(strA00 != null);
                    }
                    if (!this.A05) {
                        int iIntValue2 = this.A02.intValue();
                        boolean zA01 = true;
                        if (iIntValue2 == 0) {
                            File file3 = this.A01;
                            File fileA0F = AnonymousClass001.A0F(file3, "ProfiloInitFileConfig.json");
                            File fileA0F2 = AnonymousClass001.A0F(file3, "ProfiloInitFileConfig.json.bak");
                            if (!fileA0F.exists() && fileA0F2.exists()) {
                                A01(fileA0F2);
                            }
                            if (!fileA0F.renameTo(fileA0F2) && !(zA01 = A01(fileA0F))) {
                                fileA0F.getAbsolutePath();
                            }
                        } else if (iIntValue2 == 1 || iIntValue2 == 2) {
                            File file4 = this.A01;
                            File file5 = new File(file4, "ProfiloInitFileConfig.json");
                            if (!A01(file5)) {
                                file5.getAbsolutePath();
                                zA01 = false;
                            }
                            File file6 = new File(file4, "ProfiloInitFileConfig.json.bak");
                            if (!A01(file6)) {
                                file6.getAbsolutePath();
                                zA01 = false;
                            }
                        }
                        InterfaceC24740yW interfaceC24740yW3 = this.A00;
                        if (interfaceC24740yW3 != null) {
                            interfaceC24740yW3.Bx3(zA01);
                        }
                    }
                    if (strA00 != null) {
                        c0Mj = C054901e.A00;
                    } else {
                        try {
                            Config config = new ConfigParser(strA00).parseConfig();
                            boolean zIsDisablingConfig = config.isDisablingConfig();
                            c0Mj = config;
                            if (zIsDisablingConfig) {
                                c0Mj = C054901e.A00;
                            }
                        } catch (ConfigException e) {
                            switch (this.A02.intValue()) {
                                case 0:
                                    str = "INIT";
                                    break;
                                case 1:
                                    str = "FILE";
                                    break;
                                case 2:
                                    str = "STRING";
                                    break;
                                default:
                                    str = "OVERRIDE";
                                    break;
                            }
                            Log.w("Profilo/ProfiloConfigProvider", AbstractC10760Rg.A0k("Failed to parse config. Mode = ", str, "."), e);
                            C0Mj c0Mj3 = C054901e.A00;
                            InterfaceC24740yW interfaceC24740yW4 = this.A00;
                            c0Mj = c0Mj3;
                            if (interfaceC24740yW4 != null) {
                                interfaceC24740yW4.Bx5();
                                c0Mj = c0Mj3;
                            }
                        }
                    }
                    this.A04 = c0Mj;
                    if (c0Mj == C054901e.A00) {
                        int iIntValue3 = this.A02.intValue();
                        if (iIntValue3 != 0) {
                            if (iIntValue3 != 1) {
                                zRenameTo = false;
                                if (iIntValue3 != 2) {
                                    File fileA0F3 = AnonymousClass001.A0F(this.A01, "ProfiloOverride.json");
                                    if ((!fileA0F3.exists() || !this.A03.equals(A00(fileA0F3))) && !A02(fileA0F3, this.A03)) {
                                        Log.w("Profilo/ProfiloConfigProvider", "Failed to write immovable file");
                                    }
                                } else {
                                    try {
                                        fileCreateTempFile = File.createTempFile("ProfiloInitFileConfig.json", ".tmp", this.A01);
                                        zRenameTo = A02(fileCreateTempFile, this.A03);
                                        if (zRenameTo) {
                                        }
                                    } catch (IOException unused) {
                                    }
                                }
                                interfaceC24740yW2 = this.A00;
                                if (interfaceC24740yW2 != null) {
                                    interfaceC24740yW2.Bx7(zRenameTo);
                                }
                            } else {
                                fileCreateTempFile = null;
                            }
                            zRenameTo = fileCreateTempFile.renameTo(new File(this.A01, "ProfiloInitFileConfig.json"));
                            interfaceC24740yW2 = this.A00;
                            if (interfaceC24740yW2 != null) {
                            }
                        }
                    } else if (this.A02 == C0RG.A00) {
                        new File(this.A01, "ProfiloInitFileConfig.json.bak").delete();
                    }
                    return this.A04;
                }
                file = null;
            }
            if (strA00 != null) {
            }
            this.A04 = c0Mj;
            if (c0Mj == C054901e.A00) {
            }
            return this.A04;
        } catch (Throwable th) {
            InterfaceC24740yW interfaceC24740yW5 = this.A00;
            if (interfaceC24740yW5 != null) {
                interfaceC24740yW5.Bx5();
            }
            throw th;
        }
        strA00 = A00(file);
        interfaceC24740yW = this.A00;
        if (interfaceC24740yW != null) {
        }
        if (!this.A05) {
        }
    }

    public C01X(Context context) {
        File file = new File(context.getFilesDir(), "profilo");
        this.A01 = file;
        if (file.exists() || this.A01.mkdir()) {
            return;
        }
        this.A04 = C054901e.A00;
        Log.w("Profilo/ProfiloConfigProvider", AbstractC10760Rg.A0Z("Failed to mkdir ", this.A01.getName()));
    }

    @NeverInline
    public static boolean A01(File file) {
        if (!file.exists() || file.delete()) {
            return true;
        }
        file.deleteOnExit();
        return false;
    }
}
