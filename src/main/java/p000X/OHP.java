package p000X;

import android.net.Uri;
import com.facebook.acra.anr.StackTraceDumper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.p123io.Closeables;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public final class OHP implements Callable {

    /* renamed from: $t */
    public final int f3022$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;

    public OHP(FbUserSession fbUserSession, NP9 np9, InterfaceC90164Io interfaceC90164Io, File file, File file2, Map map, Map map2, int i) {
        this.f3022$t = i;
        this.A06 = np9;
        this.A05 = interfaceC90164Io;
        switch (i) {
            case 1:
                this.A04 = fbUserSession;
                this.A01 = file;
                this.A02 = file2;
                this.A00 = map;
                this.A03 = map2;
                break;
            case 2:
            default:
                this.A00 = map;
                this.A03 = map2;
                this.A01 = file;
                this.A02 = file2;
                this.A04 = fbUserSession;
                break;
            case 3:
                this.A01 = file;
                this.A02 = file2;
                this.A04 = fbUserSession;
                this.A00 = map;
                this.A03 = map2;
                break;
        }
    }

    /* JADX WARN: Not initialized variable reg: 9, insn: 0x022f: IF  (r9 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:100:0x0239, block:B:96:0x022f */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x03cd: IF  (r9 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:193:0x03d7, block:B:189:0x03cd */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0118  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() throws Throwable {
        boolean z;
        Object obj;
        Writer writer;
        MQA mqaA00;
        BufferedWriter bufferedWriter;
        OutputStream outputStream;
        LinkedList linkedList;
        LinkedList linkedList2;
        boolean z2;
        Object obj2;
        MQA mqaA002;
        BufferedWriter bufferedWriter2;
        Writer writer2;
        OutputStream outputStream2;
        Map map;
        Object obj3;
        Object obj4;
        File file;
        Object obj5;
        ImmutableList immutableListA0c;
        switch (this.f3022$t) {
            case 0:
                C46219Lu4 c46219Lu4 = (C46219Lu4) this.A01;
                OXZ oxz = (OXZ) this.A05;
                String name = oxz.getName();
                c46219Lu4.A09(name);
                Map extraFileFromWorkerThread = oxz.getExtraFileFromWorkerThread((File) ((C18N.A1X((InterfaceC90164Io) this.A04, 36310581240070815L) || oxz.shouldSendAsync()) ? this.A00 : this.A02), (FbUserSession) this.A03);
                c46219Lu4.A08(name);
                return extraFileFromWorkerThread;
            case 1:
                NP9 np9 = (NP9) this.A06;
                InterfaceC90164Io interfaceC90164Io = (InterfaceC90164Io) this.A05;
                if (!NP9.A04(np9, interfaceC90164Io, "stacktrace-dump.txt")) {
                    boolean z3 = C18N.A1X(interfaceC90164Io, 2342153590447800957L);
                    try {
                        MQA mqaA003 = NNX.A00((File) (z3 ? this.A01 : this.A02), "stacktrace-dump.txt");
                        try {
                            OutputStream outputStream3 = mqaA003.A01;
                            StackTraceDumper.dumpStackTraces(outputStream3);
                            Uri uri = mqaA003.A00;
                            Closeables.A00(outputStream3, false);
                            if (uri != null) {
                                Map map2 = (Map) (z3 ? this.A00 : this.A03);
                                C24750yX.A0F(map2);
                                AbstractC93734aB.A1S(uri, "stacktrace-dump.txt", map2);
                                break;
                            }
                        } catch (Throwable th) {
                            Closeables.A00(mqaA003.A01, false);
                            throw th;
                        }
                    } catch (Exception e) {
                        NHJ.A02(AbstractC10760Rg.A0Z(NP9.A0P, "saveStackTraceDump"), "failed to save stack trace dump", e);
                        break;
                    }
                }
                break;
            case 2:
                NP9 np92 = (NP9) this.A06;
                InterfaceC90164Io interfaceC90164Io2 = (InterfaceC90164Io) this.A05;
                if (NP9.A04(np92, interfaceC90164Io2, "extra_data.txt") || C18N.A1X(interfaceC90164Io2, 36310581233648250L)) {
                    z2 = true;
                    obj2 = this.A01;
                } else {
                    z2 = false;
                    obj2 = this.A02;
                }
                File file2 = (File) obj2;
                ImmutableMap immutableMap = (ImmutableMap) this.A04;
                try {
                    try {
                        mqaA002 = NNX.A00(file2, "extra_data.txt");
                        try {
                            outputStream2 = mqaA002.A01;
                            bufferedWriter2 = new BufferedWriter(new PrintWriter(new OutputStreamWriter(outputStream2, "UTF8")));
                        } catch (IOException e2) {
                            e = e2;
                            bufferedWriter2 = null;
                        }
                        try {
                            Iterator itA15 = ECH.A15(immutableMap);
                            while (itA15.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA15);
                                String strA0j = AnonymousClass001.A0j(entryA13);
                                String strA0i = AnonymousClass001.A0i(entryA13);
                                C24750yX.A0F(strA0j);
                                bufferedWriter2.write(AbstractC22352AkD.A0y("[^a-zA-Z0-9_ ]").A01(strA0j, "_"));
                                bufferedWriter2.write(9);
                                bufferedWriter2.write(strA0i);
                                bufferedWriter2.newLine();
                            }
                            Uri uri2 = mqaA002.A00;
                            try {
                                bufferedWriter2.close();
                            } catch (IOException e3) {
                                NHJ.A01("DebugInfo.Close", "failed to close DebugInfo writer", e3);
                            }
                            try {
                                outputStream2.close();
                            } catch (IOException e4) {
                                NHJ.A01("DebugInfo.Attachment.Save", "failed to close DebugInfo attachment", e4);
                            }
                            if (uri2 != null) {
                                Map map3 = (Map) (z2 ? this.A00 : this.A03);
                                C24750yX.A0F(map3);
                                AbstractC93734aB.A1S(uri2, "extra_data.txt", map3);
                            }
                        } catch (IOException e5) {
                            e = e5;
                            String str = NP9.A0P;
                            NHJ.A02(AbstractC10760Rg.A0Z(str, "DebugInfo.Save"), "failed to write DebugInfo attachment", e);
                            if (bufferedWriter2 != null) {
                                try {
                                    bufferedWriter2.close();
                                } catch (IOException e6) {
                                    NHJ.A00(str, "DebugInfo.Close", "failed to close DebugInfo writer", e6);
                                }
                            }
                            if (mqaA002 != null) {
                                try {
                                    mqaA002.A01.close();
                                } catch (IOException e7) {
                                    NHJ.A00(str, "DebugInfo.Attachment.Save", "failed to close DebugInfo attachment", e7);
                                }
                            }
                            return C0Es.A00;
                        }
                    } catch (IOException e8) {
                        e = e8;
                        mqaA002 = null;
                        bufferedWriter2 = null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (writer2 != null) {
                        try {
                            writer2.close();
                            break;
                        } catch (IOException e9) {
                            NHJ.A01("DebugInfo.Close", "failed to close DebugInfo writer", e9);
                            break;
                        }
                    }
                }
                break;
            case 3:
                NP9 np93 = (NP9) this.A06;
                InterfaceC90164Io interfaceC90164Io3 = (InterfaceC90164Io) this.A05;
                if (NP9.A04(np93, interfaceC90164Io3, "attribution_id_debug.txt") || C18N.A1X(interfaceC90164Io3, 2342153590447866494L)) {
                    z = true;
                    obj = this.A01;
                } else {
                    z = false;
                    obj = this.A02;
                }
                File file3 = (File) obj;
                try {
                    try {
                        C55592e6 c55592e6 = (C55592e6) AbstractC29061Hl.A06((AnonymousClass473) this.A04, 65831);
                        mqaA00 = NNX.A00(file3, "attribution_id_debug.txt");
                        try {
                            outputStream = mqaA00.A01;
                            bufferedWriter = new BufferedWriter(new PrintWriter(outputStream));
                        } catch (IOException e10) {
                            e = e10;
                            bufferedWriter = null;
                        }
                        try {
                            String strA0A = c55592e6.A0A();
                            bufferedWriter.write("Attribution Id:");
                            bufferedWriter.newLine();
                            bufferedWriter.write(strA0A);
                            bufferedWriter.newLine();
                            bufferedWriter.newLine();
                            bufferedWriter.write("Visitation Id:");
                            bufferedWriter.newLine();
                            C1PD c1pd = np93.A0B;
                            synchronized (c1pd) {
                                try {
                                    linkedList = c1pd.A01;
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            }
                            ECJ.A1E(bufferedWriter, linkedList);
                            bufferedWriter.newLine();
                            bufferedWriter.newLine();
                            bufferedWriter.write("HSM Stack:");
                            bufferedWriter.newLine();
                            synchronized (c1pd) {
                                try {
                                    linkedList2 = c1pd.A09;
                                } catch (Throwable th4) {
                                    throw th4;
                                }
                            }
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            Iterator itA0z = C18N.A0z(linkedList2);
                            while (itA0z.hasNext()) {
                                sbA0k.append(C18N.A0o(itA0z));
                                String strA00 = C18M.A00(28);
                                sbA0k.append(System.getProperty(strA00));
                                sbA0k.append(System.getProperty(strA00));
                            }
                            bufferedWriter.write(C24750yX.A03(sbA0k));
                            bufferedWriter.newLine();
                            bufferedWriter.newLine();
                            Uri uri3 = mqaA00.A00;
                            try {
                                bufferedWriter.close();
                            } catch (IOException e11) {
                                NHJ.A01("AttributionIdDebug.Close", "failed to close AttributionIdDebug attachment writer", e11);
                            }
                            try {
                                outputStream.close();
                            } catch (IOException e12) {
                                NHJ.A01("AttributionIdDebug.Attachment.Close", "failed to close AttributionIdDebug attachment", e12);
                            }
                            if (uri3 != null) {
                                Map map4 = (Map) (z ? this.A00 : this.A03);
                                C24750yX.A0F(map4);
                                AbstractC93734aB.A1S(uri3, "attribution_id_debug.txt", map4);
                            }
                        } catch (IOException e13) {
                            e = e13;
                            String str2 = NP9.A0P;
                            NHJ.A02(AbstractC10760Rg.A0Z(str2, "AttributionIdDebug.Generate"), "failed to generate AttributionIdDebug attachment", e);
                            if (bufferedWriter != null) {
                                try {
                                    bufferedWriter.close();
                                } catch (IOException e14) {
                                    NHJ.A00(str2, "AttributionIdDebug.Close", "failed to close AttributionIdDebug attachment writer", e14);
                                }
                            }
                            if (mqaA00 != null) {
                                try {
                                    mqaA00.A01.close();
                                } catch (IOException e15) {
                                    NHJ.A00(str2, "AttributionIdDebug.Attachment.Close", "failed to close AttributionIdDebug attachment", e15);
                                }
                            }
                            return C0Es.A00;
                        }
                    } catch (IOException e16) {
                        e = e16;
                        mqaA00 = null;
                        bufferedWriter = null;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    if (writer != null) {
                        try {
                            writer.close();
                            break;
                        } catch (IOException e17) {
                            NHJ.A01("AttributionIdDebug.Close", "failed to close AttributionIdDebug attachment writer", e17);
                            break;
                        }
                    }
                }
                break;
            default:
                NP9 np94 = (NP9) this.A06;
                InterfaceC90164Io interfaceC90164Io4 = (InterfaceC90164Io) this.A05;
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164Io4;
                boolean z4 = false;
                if (mobileConfigUnsafeContext.Ac4(36310581240070815L) || mobileConfigUnsafeContext.Ac4(2342153590447211128L)) {
                    map = (Map) this.A00;
                    obj3 = this.A01;
                } else {
                    map = (Map) this.A03;
                    obj3 = this.A02;
                }
                File file4 = (File) obj3;
                if (mobileConfigUnsafeContext.Ac4(36310581236859538L)) {
                    FbUserSession fbUserSession = (FbUserSession) this.A04;
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US);
                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Etc/UTC"));
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    try {
                        immutableListA0c = C48427N4p.A00(fbUserSession);
                    } catch (Exception e18) {
                        NHJ.A02(AbstractC10760Rg.A0Z(NP9.A0P, "getRecentLogFiles"), "failed to get recent log files", e18);
                        immutableListA0c = C18N.A0c();
                    }
                    C4GG c4ggA0e = C18N.A0e(immutableListA0c);
                    while (c4ggA0e.hasNext()) {
                        File file5 = (File) c4ggA0e.next();
                        String strA0k = AbstractC10760Rg.A0k("debuglog-", AbstractC22357AkI.A12(simpleDateFormat, file5.lastModified()), ".txt");
                        try {
                            MQA mqaA004 = NNX.A00(file4, strA0k);
                            OutputStream outputStream4 = mqaA004.A01;
                            new C101564oY(file5).A01(outputStream4);
                            outputStream4.flush();
                            outputStream4.close();
                            AbstractC93734aB.A1S(mqaA004.A00, strA0k, linkedHashMapA10);
                        } catch (IOException e19) {
                            NHJ.A02(AbstractC10760Rg.A0Z(NP9.A0P, "DebugLog.Copy"), AbstractC10760Rg.A0Z("failed to copy debuglog file: ", file5.getName()), e19);
                        }
                    }
                    map.putAll(linkedHashMapA10);
                }
                if (!map.isEmpty()) {
                    if (mobileConfigUnsafeContext.Ac4(36314021502591001L)) {
                        if (NP9.A04(np94, interfaceC90164Io4, "debuglog-latest.txt") || mobileConfigUnsafeContext.Ac4(2342153590447211128L)) {
                            file = (File) this.A01;
                            obj5 = this.A00;
                        } else {
                            file = (File) this.A02;
                            obj5 = this.A03;
                        }
                        Map map5 = (Map) obj5;
                        C24750yX.A0F(map5);
                        NP9.A03(interfaceC90164Io4, file, "debuglog-latest.txt", map5, false);
                    }
                    if (mobileConfigUnsafeContext.Ac4(36310581239743134L)) {
                        if (NP9.A04(np94, interfaceC90164Io4, "debuglog-latest-critical.txt") || mobileConfigUnsafeContext.Ac4(2342153590447211128L)) {
                            z4 = true;
                            obj4 = this.A01;
                        } else {
                            obj4 = this.A02;
                        }
                        File file6 = (File) obj4;
                        Map map6 = (Map) (z4 ? this.A00 : this.A03);
                        C24750yX.A0F(map6);
                        NP9.A03(interfaceC90164Io4, file6, "debuglog-latest-critical.txt", map6, true);
                        break;
                    }
                }
                break;
        }
        return C0Es.A00;
        if (mqaA00 != null) {
            try {
                mqaA00.A01.close();
                throw th;
            } catch (IOException e20) {
                NHJ.A01("AttributionIdDebug.Attachment.Close", "failed to close AttributionIdDebug attachment", e20);
                throw th;
            }
        }
        if (mqaA002 != null) {
            try {
                mqaA002.A01.close();
                throw th;
            } catch (IOException e21) {
                NHJ.A01("DebugInfo.Attachment.Save", "failed to close DebugInfo attachment", e21);
                throw th;
            }
        }
    }

    public OHP(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        this.f3022$t = i;
        this.A01 = obj4;
        this.A05 = obj3;
        this.A06 = obj2;
        this.A04 = obj5;
        this.A00 = obj6;
        this.A02 = obj7;
        this.A03 = obj;
    }
}
