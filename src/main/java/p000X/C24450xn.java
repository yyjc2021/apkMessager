package p000X;

import android.os.Build;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.systrace.Systrace;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.0xn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C24450xn implements InterfaceC16480iN {
    @Override // p000X.InterfaceC16480iN
    public void Cas() {
        AbstractC24410xi abstractC24410xi = AbstractC24410xi.$redex_init_class;
    }

    @Override // p000X.InterfaceC16480iN
    public void Car() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        AbstractC24410xi.A00();
        if ((1 & AbstractC23620vY.A02) != 0) {
            StringBuilder sbA0l = AnonymousClass001.A0l(StringTreeSet.OFFSET_BASE_ENCODING);
            sbA0l.append("Android trace tags: ");
            sbA0l.append(AbstractC12590aM.A00("debug.atrace.tags.enableflags", 0L));
            sbA0l.append(", Facebook trace tags: ");
            sbA0l.append(AbstractC23620vY.A02);
            Systrace.A0D("process_labels", 0, sbA0l.toString());
        }
        if ((64 & AbstractC23620vY.A02) != 0) {
            try {
                FileReader fileReader = new FileReader("/proc/self/cmdline");
                try {
                    BufferedReader bufferedReader = new BufferedReader(fileReader);
                    try {
                        String line = bufferedReader.readLine();
                        int iIndexOf = line.indexOf(0);
                        if (iIndexOf >= 0) {
                            line = line.substring(0, iIndexOf);
                        }
                        bufferedReader.close();
                        fileReader.close();
                        Systrace.A0D("process_name", 0, line);
                        String strA02 = AbstractC12590aM.A02("dalvik.vm.heapgrowthlimit");
                        String strA022 = AbstractC12590aM.A02("dalvik.vm.heapmaxfree");
                        String strA023 = AbstractC12590aM.A02("dalvik.vm.heapminfree");
                        Systrace.A0D("process_labels", 0, String.format("device=%s,heapgrowthlimit=%s,heapstartsize=%s,heapminfree=%s,heapmaxfree=%s,heaptargetutilization=%s", Build.MODEL, strA02, AbstractC12590aM.A02("dalvik.vm.heapstartsize"), strA022, strA023, AbstractC12590aM.A02("dalvik.vm.heaptargetutilization")));
                    } finally {
                    }
                } finally {
                }
            } catch (IOException e) {
                throw AnonymousClass001.A0U(e);
            }
        }
    }
}
