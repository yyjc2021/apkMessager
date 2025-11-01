package p000X;

import com.facebook.acra.criticaldata.CriticalAppData;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* loaded from: classes9.dex */
public final class NP0 {
    public long A00;
    public InterfaceC56076RvQ A01;
    public InterfaceC55720RnL A02;
    public C46880MUe A03;
    public File A04;
    public ScheduledExecutorService A06;
    public static final long A0A = 7 * AbstractC22360AkL.A08();
    public static final NP0 A09 = new NP0();
    public String A05 = "";
    public final AtomicBoolean A08 = new AtomicBoolean();
    public final Runnable A07 = new O95(this);

    public static final File A00(NP0 np0, String str, String str2) {
        File file = np0.A04;
        if (file != null) {
            return AnonymousClass001.A0F(file, C18N.A0x(Locale.ROOT, "%s_%s", Arrays.copyOf(new Object[]{str, str2}, 2)));
        }
        C24750yX.A0O("folder");
        throw C0RU.createAndThrow();
    }

    public static final void A01(NP0 np0) throws IOException {
        HashMap mapA0w = AnonymousClass001.A0w();
        NF4 nf4 = NF4.A03;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        nf4.A00.drainTo(arrayListA0t);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            MY9 my9 = (MY9) it.next();
            String str = my9.A02;
            if (CriticalAppData.DEVICE_ID.equals(str)) {
                str = np0.A05;
            }
            String strA0x = C18N.A0x(Locale.ROOT, "%s_%s", Arrays.copyOf(new Object[]{str, my9.A04}, 2));
            List listA0t = (List) mapA0w.get(strA0x);
            if (listA0t == null) {
                listA0t = AnonymousClass001.A0t();
                mapA0w.put(strA0x, listA0t);
            }
            listA0t.add(my9.toString());
        }
        Iterator itA10 = AnonymousClass001.A10(mapA0w);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            String strA0j = AnonymousClass001.A0j(entryA13);
            List list = (List) entryA13.getValue();
            File file = np0.A04;
            if (file == null) {
                C24750yX.A0O("folder");
                throw C0RU.createAndThrow();
            }
            C24750yX.A0G(strA0j, 1);
            File fileA0F = AnonymousClass001.A0F(file, strA0j);
            C24750yX.A0G(list, 1);
            try {
                try {
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(fileA0F, true));
                    try {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            bufferedWriter.write(AnonymousClass001.A0h(it2));
                            bufferedWriter.newLine();
                        }
                        bufferedWriter.close();
                    } catch (IOException unused) {
                        bufferedWriter.close();
                    } catch (Throwable th) {
                        try {
                            bufferedWriter.close();
                            throw th;
                        } catch (IOException unused2) {
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } catch (IOException unused3) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(NP0 np0, String str, String str2, String str3) throws Throwable {
        InterfaceC56076RvQ interfaceC56076RvQ;
        String strA00;
        FileWriter fileWriter;
        A01(np0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        long length = A00(np0, str, str2).length();
        if (length > 0) {
            arrayListA0t.add(new String(AbstractC10760Rg.A0S("{\"fileSizeInBytes\": ", '}', length)));
        }
        File fileA00 = A00(np0, str, str2);
        LinkedList linkedListA11 = C18N.A11();
        try {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(fileA00), "UTF-8"));
                try {
                    for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                        linkedListA11.add(line);
                    }
                    fileWriter = new FileWriter(fileA00, false);
                    try {
                        fileWriter.flush();
                        try {
                            bufferedReader.close();
                        } catch (IOException unused) {
                        }
                        fileWriter.close();
                    } catch (IOException unused2) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused3) {
                        }
                        if (fileWriter != null) {
                            fileWriter.close();
                        }
                        arrayListA0t.addAll(linkedListA11);
                        if (arrayListA0t.isEmpty()) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            bufferedReader.close();
                        } catch (IOException unused4) {
                        }
                        if (fileWriter == null) {
                            throw th;
                        }
                        try {
                            fileWriter.close();
                            throw th;
                        } catch (IOException unused5) {
                            throw th;
                        }
                    }
                } catch (IOException unused6) {
                    fileWriter = null;
                } catch (Throwable th2) {
                    th = th2;
                    fileWriter = null;
                }
            } catch (IOException unused7) {
            }
            arrayListA0t.addAll(linkedListA11);
            if (arrayListA0t.isEmpty()) {
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("waterfall_id", str3);
                mapA0w.put(FalcoACSProvider.TAG, str2);
                mapA0w.put("traces", new JSONArray((Collection) arrayListA0t).toString());
                if (!C24750yX.areEqual(str2, "player")) {
                    interfaceC56076RvQ = np0.A01;
                    if (interfaceC56076RvQ != null) {
                        strA00 = AbstractC50862Ofx.A00(95);
                        interfaceC56076RvQ.logEvent(strA00, mapA0w);
                        return;
                    }
                    C24750yX.A0O("eventLogger");
                    throw C0RU.createAndThrow();
                }
                mapA0w.put(AbstractC50862Ofx.A00(267), np0.A05);
                mapA0w.put("composer_session_id", np0.A05);
                interfaceC56076RvQ = np0.A01;
                if (interfaceC56076RvQ != null) {
                    strA00 = "media_player_debug_info";
                    interfaceC56076RvQ.logEvent(strA00, mapA0w);
                    return;
                }
                C24750yX.A0O("eventLogger");
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public static final void A03(NP0 np0, boolean z) {
        String str;
        File file = np0.A04;
        if (file == null) {
            str = "folder";
        } else {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            InterfaceC55720RnL interfaceC55720RnL = np0.A02;
            if (interfaceC55720RnL != null) {
                long jAMU = interfaceC55720RnL.AMU();
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile() && (z || jAMU - file2.lastModified() > A0A)) {
                        file2.delete();
                    }
                }
                return;
            }
            str = "clock";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final void A04(String str) {
        C24750yX.A0G(str, 0);
        if (this.A08.get()) {
            ScheduledExecutorService scheduledExecutorService = this.A06;
            if (scheduledExecutorService == null) {
                C24750yX.A0O("scheduler");
                throw C0RU.createAndThrow();
            }
            scheduledExecutorService.execute(new OCP(this, str));
        }
    }

    public final void A05(String str, String str2) {
        C24750yX.A0G(str, 0);
        if (this.A08.get()) {
            ScheduledExecutorService scheduledExecutorService = this.A06;
            if (scheduledExecutorService == null) {
                C24750yX.A0O("scheduler");
                throw C0RU.createAndThrow();
            }
            scheduledExecutorService.execute(new OEH(this, str, str2));
        }
    }

    public final void A06(String str, String str2, String str3) {
        AbstractC93754aD.A1K(str, str3);
        if (this.A08.get()) {
            ScheduledExecutorService scheduledExecutorService = this.A06;
            if (scheduledExecutorService == null) {
                C24750yX.A0O("scheduler");
                throw C0RU.createAndThrow();
            }
            scheduledExecutorService.execute(new OFD(this, str, str2, str3));
        }
    }
}
