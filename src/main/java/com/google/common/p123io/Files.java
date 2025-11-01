package com.google.common.p123io;

import com.google.common.base.Preconditions;
import com.google.common.collect.RegularImmutableSet;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import p000X.AbstractC112445Ot;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C101564oY;
import p000X.C101574oZ;

/* loaded from: classes4.dex */
public abstract class Files {
    @Deprecated
    public static String A00(File file, Charset charset) {
        if (file != null) {
            Preconditions.checkNotNull(charset);
            return new String(C101564oY.A00(file), charset);
        }
        Preconditions.checkNotNull(file);
        throw C0RU.createAndThrow();
    }

    public static String A01(String fullName) {
        Preconditions.checkNotNull(fullName);
        String name = AnonymousClass001.A0G(fullName).getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf == -1 ? "" : name.substring(iLastIndexOf + 1);
    }

    public static String A02(String file) {
        Preconditions.checkNotNull(file);
        String name = AnonymousClass001.A0G(file).getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf == -1 ? name : AnonymousClass001.A0d(name, iLastIndexOf);
    }

    public static void A03(File from, File to) {
        Preconditions.checkArgument(!from.equals(to), "Source %s and destination %s must be different", from, to);
        C101564oY c101564oY = new C101564oY(from);
        RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
        C101574oZ c101574oZ = new C101574oZ(C101574oZ.A03);
        try {
            FileInputStream fileInputStream = new FileInputStream(c101564oY.A00);
            c101574oZ.A00(fileInputStream);
            FileOutputStream fileOutputStream = new FileOutputStream(to, regularImmutableSet.contains(FileWriteMode.A01));
            c101574oZ.A00(fileOutputStream);
            AbstractC112445Ot.A00(fileInputStream, fileOutputStream);
        } finally {
        }
    }

    public static void A04(File from, byte[] to) {
        Preconditions.checkNotNull(from);
        RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
        Preconditions.checkNotNull(to);
        FileOutputStream fileOutputStream = new FileOutputStream(from, regularImmutableSet.contains(FileWriteMode.A01));
        try {
            fileOutputStream.write(to);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }
}
