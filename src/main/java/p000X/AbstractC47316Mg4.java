package p000X;

import android.util.JsonWriter;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Throwables;
import java.io.IOException;
import java.io.StringWriter;
import java.util.Map;

/* renamed from: X.Mg4, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47316Mg4 {
    public static void A00(Throwable th, Map map) {
        String message;
        map.put(TraceFieldType.ErrorCode, AbstractC93734aB.A10());
        if (th != null) {
            try {
                StringWriter stringWriter = new StringWriter();
                JsonWriter jsonWriter = new JsonWriter(stringWriter);
                AbstractC059703u.A02(jsonWriter, th);
                jsonWriter.close();
                map.put("error_stacktrace", C24750yX.A03(stringWriter));
                C79183m8 c79183m8 = (C79183m8) AbstractC059703u.A01(C79183m8.class, th);
                if (c79183m8 != null) {
                    C18N.A1N(TraceFieldType.ErrorCode, map, c79183m8.AnZ().A00());
                    message = c79183m8.AnZ().A03().replaceFirst("^\\(\\#\\d+\\)\\s", "");
                } else {
                    message = Throwables.getRootCause(th).getMessage();
                }
                map.put("error_message", message);
                ServiceException serviceException = (ServiceException) AbstractC059703u.A01(ServiceException.class, th);
                if (serviceException != null) {
                    C18N.A1N(TraceFieldType.ErrorCode, map, serviceException.errorCode.mAsInt);
                }
            } catch (IOException e) {
                throw AnonymousClass001.A0J(e);
            }
        }
    }
}
