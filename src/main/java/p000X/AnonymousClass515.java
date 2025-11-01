package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.Map;

/* renamed from: X.515, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass515 implements Runnable {
    public static final String __redex_internal_original_name = "LoggingMetadataStore$flushMetadata$1";
    public final /* synthetic */ C60802pI A00;

    public AnonymousClass515(C60802pI c60802pI) {
        this.A00 = c60802pI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C60802pI c60802pI = this.A00;
        synchronized (c60802pI) {
            C60802pI.A02(c60802pI);
            C60802pI.A01(c60802pI);
            try {
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(C60802pI.A00(c60802pI), false));
                try {
                    C60802pI.A00(c60802pI).getPath();
                    for (Map.Entry entry : c60802pI.A02.entrySet()) {
                        String str = (String) entry.getKey();
                        Map map = (Map) entry.getValue();
                        outputStreamWriter.write(str);
                        for (Map.Entry entry2 : map.entrySet()) {
                            String str2 = (String) entry2.getKey();
                            String str3 = (String) entry2.getValue();
                            outputStreamWriter.write(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            outputStreamWriter.write(str2);
                            outputStreamWriter.write(":");
                            outputStreamWriter.write(str3);
                        }
                        outputStreamWriter.write("\n");
                    }
                    outputStreamWriter.close();
                } finally {
                }
            } catch (IOException e) {
                C18960nH.A0Q(C18M.A00(782), e, "Unable to write usage log");
            }
        }
    }
}
