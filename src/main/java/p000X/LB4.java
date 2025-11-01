package p000X;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class LB4 {
    public static Integer A00(Field field) {
        Class<?> type = field.getType();
        Class<?> componentType = type.getComponentType();
        if (type.isArray() && componentType != null && Parcelable.class.isAssignableFrom(componentType)) {
            return C0RG.A0j;
        }
        if (type.isArray() && componentType != null && String.class.isAssignableFrom(componentType)) {
            return C0RG.A0u;
        }
        if (type.isArray() && componentType != null && Byte.TYPE.isAssignableFrom(componentType)) {
            return C0RG.A15;
        }
        if (type.isArray() && componentType != null && Integer.TYPE.isAssignableFrom(componentType)) {
            return C0RG.A1O;
        }
        if (Bundle.class.isAssignableFrom(type)) {
            return C0RG.A0Y;
        }
        if (Parcelable.class.isAssignableFrom(type)) {
            return C0RG.A00;
        }
        if (IBinder.class.isAssignableFrom(type)) {
            return C0RG.A01;
        }
        if (IInterface.class.isAssignableFrom(type)) {
            return C0RG.A1G;
        }
        if (type == List.class || type == ArrayList.class) {
            return (LB9.A00(field) != String.class || LB9.A02(field)) ? C0RG.A0N : C0RG.A0C;
        }
        if (type == Map.class || type == HashMap.class) {
            return C0RG.A08;
        }
        if (type == Integer.TYPE || type == Integer.class) {
            return C0RG.A02;
        }
        if (type == Boolean.TYPE || type == Boolean.class) {
            return C0RG.A04;
        }
        if (type == Long.TYPE || type == Long.class) {
            return C0RG.A03;
        }
        if (type == Float.TYPE || type == Float.class) {
            return C0RG.A05;
        }
        if (type == Double.TYPE || type == Double.class) {
            return C0RG.A06;
        }
        if (type == Byte.TYPE || type == Byte.class) {
            return C0RG.A09;
        }
        if (type == String.class) {
            return C0RG.A07;
        }
        throw AnonymousClass001.A0T(AnonymousClass001.A0Z(type, "Type is not yet usable with SafeParcelUtil: ", AnonymousClass001.A0k()));
    }
}
