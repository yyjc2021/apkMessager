package p000X;

import android.content.Context;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collection;
import org.json.JSONArray;

/* renamed from: X.0cb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C13900cb extends AbstractC13880cZ {
    public Context A00;
    public Object A01;
    public Field A02;
    public Field A03;
    public Field A04;
    public Field A05;

    public static JSONArray A00(C13900cb c13900cb, Field field) {
        try {
            int[] iArr = (int[]) field.get(c13900cb.A01);
            return iArr != null ? new JSONArray((Collection) Arrays.asList(iArr)) : new JSONArray();
        } catch (Throwable unused) {
            return new JSONArray();
        }
    }
}
