package p000X;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.io.IOException;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.0P9, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0P9 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C0P9[] A01;
    public static final C0P9 A02;
    public static final C0P9 A03;
    public static final C0P9 A04;
    public static final C0P9 A05;
    public static final C0P9 A06;
    public static final C0P9 A07;
    public static final C0P9 A08;
    public static final C0P9 A09;
    public static final C0P9 A0A;

    public final C0PK A00(Context context) {
        C24750yX.A0G(context, 0);
        try {
            String strA01 = A01(context);
            C24750yX.A0G(strA01, 1);
            return new C0PK(strA01);
        } catch (IOException unused) {
            throw AnonymousClass001.A0V("Cannot resolve the scope's path with passed in context.");
        }
    }

    public abstract String A01(Context context);

    static {
        C0P9 c0p9 = new C0P9() { // from class: X.0PA
            @Override // p000X.C0P9
            public String A01(Context context) throws IOException {
                C24750yX.A0G(context, 0);
                String canonicalPath = context.getCacheDir().getCanonicalPath();
                C24750yX.A0C(canonicalPath);
                return canonicalPath;
            }
        };
        A02 = c0p9;
        C0P9 c0p92 = new C0P9() { // from class: X.0PB
            @Override // p000X.C0P9
            public String A01(Context context) throws IOException {
                C24750yX.A0G(context, 0);
                String canonicalPath = context.getFilesDir().getCanonicalPath();
                C24750yX.A0C(canonicalPath);
                return canonicalPath;
            }
        };
        A03 = c0p92;
        C0P9 c0p93 = new C0P9() { // from class: X.0PC
            @Override // p000X.C0P9
            public String A01(Context context) throws IOException {
                C24750yX.A0G(context, 0);
                File externalFilesDir = context.getExternalFilesDir(null);
                if (externalFilesDir == null) {
                    throw AnonymousClass001.A0V("Your scope does not exist on device yet.");
                }
                String canonicalPath = externalFilesDir.getCanonicalPath();
                C24750yX.A0C(canonicalPath);
                return canonicalPath;
            }
        };
        A0A = c0p93;
        C0P9 c0p94 = new C0P9() { // from class: X.0PD
            @Override // p000X.C0P9
            public String A01(Context context) throws IOException {
                C24750yX.A0G(context, 0);
                File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DCIM);
                if (externalFilesDir == null) {
                    throw AnonymousClass001.A0V("Your scope does not exist on device yet.");
                }
                String canonicalPath = externalFilesDir.getCanonicalPath();
                C24750yX.A0C(canonicalPath);
                return canonicalPath;
            }
        };
        A05 = c0p94;
        C0P9 c0p95 = new C0P9() { // from class: X.0PE
            @Override // p000X.C0P9
            public String A01(Context context) throws IOException {
                File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM);
                if (externalStoragePublicDirectory == null) {
                    throw AnonymousClass001.A0V("Your scope does not exist on device yet.");
                }
                String canonicalPath = externalStoragePublicDirectory.getCanonicalPath();
                C24750yX.A0C(canonicalPath);
                return canonicalPath;
            }
        };
        A06 = c0p95;
        C0P9 c0p96 = new C0P9() { // from class: X.0PF
            @Override // p000X.C0P9
            public String A01(Context context) throws IOException {
                C24750yX.A0G(context, 0);
                File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
                if (externalFilesDir == null) {
                    throw AnonymousClass001.A0V("Your scope does not exist on device yet.");
                }
                String canonicalPath = externalFilesDir.getCanonicalPath();
                C24750yX.A0C(canonicalPath);
                return canonicalPath;
            }
        };
        A09 = c0p96;
        C0P9 c0p97 = new C0P9() { // from class: X.0PG
            @Override // p000X.C0P9
            public String A01(Context context) throws IOException {
                C24750yX.A0G(context, 0);
                File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_MOVIES);
                if (externalFilesDir == null) {
                    throw AnonymousClass001.A0V("Your scope does not exist on device yet.");
                }
                String canonicalPath = externalFilesDir.getCanonicalPath();
                C24750yX.A0C(canonicalPath);
                return canonicalPath;
            }
        };
        A08 = c0p97;
        C0P9 c0p98 = new C0P9() { // from class: X.0PH
            @Override // p000X.C0P9
            public String A01(Context context) throws IOException {
                C24750yX.A0G(context, 0);
                File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
                if (externalFilesDir == null) {
                    throw AnonymousClass001.A0V("Your scope does not exist on device yet.");
                }
                String canonicalPath = externalFilesDir.getCanonicalPath();
                C24750yX.A0C(canonicalPath);
                return canonicalPath;
            }
        };
        A07 = c0p98;
        C0P9 c0p99 = new C0P9() { // from class: X.0PI
            @Override // p000X.C0P9
            public String A01(Context context) throws IOException {
                C24750yX.A0G(context, 0);
                File externalCacheDir = context.getExternalCacheDir();
                if (externalCacheDir == null) {
                    throw AnonymousClass001.A0V("Your scope does not exist on device yet.");
                }
                String canonicalPath = externalCacheDir.getCanonicalPath();
                C24750yX.A0C(canonicalPath);
                return canonicalPath;
            }
        };
        A04 = c0p99;
        C0P9[] c0p9Arr = {c0p9, c0p92, c0p93, c0p94, c0p95, c0p96, c0p97, c0p98, c0p99, new C0P9() { // from class: X.0PJ
            @Override // p000X.C0P9
            public String A01(Context context) throws IOException {
                String canonicalPath = AnonymousClass001.A0G("/").getCanonicalPath();
                C24750yX.A0C(canonicalPath);
                return canonicalPath;
            }
        }};
        A01 = c0p9Arr;
        A00 = AbstractC269016z.A00(c0p9Arr);
    }

    public C0P9(String str, int i) {
    }
}
