package com.facebook.forker;

import java.io.FileDescriptor;
import java.lang.reflect.Field;
import p000X.AnonymousClass001;

/* renamed from: com.facebook.forker.Fd */
/* loaded from: classes.dex */
public final class C0104Fd {
    public static volatile Field mDescriptorField;

    public static int fileno(FileDescriptor fileDescriptor) {
        try {
            Field fieldA0s = mDescriptorField;
            if (fieldA0s == null) {
                fieldA0s = AnonymousClass001.A0s(FileDescriptor.class, "descriptor");
                mDescriptorField = fieldA0s;
            }
            return fieldA0s.getInt(fileDescriptor);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    /* renamed from: of */
    public static FileDescriptor m65of(int i) throws IllegalAccessException, IllegalArgumentException {
        FileDescriptor fileDescriptor = new FileDescriptor();
        try {
            Field fieldA0s = mDescriptorField;
            if (fieldA0s == null) {
                fieldA0s = AnonymousClass001.A0s(FileDescriptor.class, "descriptor");
                mDescriptorField = fieldA0s;
            }
            fieldA0s.setInt(fileDescriptor, i);
            return fileDescriptor;
        } catch (IllegalAccessException | NoSuchFieldException e) {
            throw AnonymousClass001.A0U(e);
        }
    }
}
